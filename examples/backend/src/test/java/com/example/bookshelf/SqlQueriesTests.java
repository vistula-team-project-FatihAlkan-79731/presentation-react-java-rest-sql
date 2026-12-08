package com.example.bookshelf;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The SQL examples from the presentation (examples/database/queries.sql),
 * executed against the real schema so we know they are correct.
 */
@SpringBootTest
@Transactional
class SqlQueriesTests {

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private PlatformTransactionManager txManager;

    @Test
    void innerJoinReturnsBooksWithCategoryName() {
        List<Map<String, Object>> rows = jdbc.queryForList("""
                SELECT b.title, c.name AS category
                FROM books b
                INNER JOIN categories c ON c.id = b.category_id
                WHERE c.name = 'Fantasy'
                ORDER BY b.title""");
        assertThat(rows).hasSize(3);
        assertThat(rows.get(0).get("title")).isEqualTo("A Wizard of Earthsea");
    }

    @Test
    void leftJoinKeepsCategoryWithoutBooks() {
        Long history = jdbc.queryForObject("""
                SELECT COUNT(b.id)
                FROM categories c
                LEFT JOIN books b ON b.category_id = c.id
                WHERE c.name = 'History'""", Long.class);
        assertThat(history).isZero();
    }

    @Test
    void groupByWithHavingFindsBigCategories() {
        List<String> names = jdbc.queryForList("""
                SELECT c.name
                FROM categories c
                JOIN books b ON b.category_id = c.id
                GROUP BY c.name
                HAVING COUNT(*) >= 4
                ORDER BY c.name""", String.class);
        assertThat(names).containsExactly("Novel", "Science Fiction");
    }

    @Test
    void subqueryFindsBooksLongerThanAverage() {
        Long count = jdbc.queryForObject("""
                SELECT COUNT(*) FROM books
                WHERE pages > (SELECT AVG(pages) FROM books)""", Long.class);
        assertThat(count).isEqualTo(6);
    }

    @Test
    void foreignKeyRejectsUnknownCategory() {
        assertThatThrownBy(() -> jdbc.update(
                "INSERT INTO books (title, author, category_id) VALUES ('X', 'Y', 999)"))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void foreignKeyRestrictBlocksDeletingUsedCategory() {
        assertThatThrownBy(() -> jdbc.update("DELETE FROM categories WHERE id = 1"))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void checkConstraintRejectsNegativePages() {
        assertThatThrownBy(() -> jdbc.update(
                "INSERT INTO books (title, author, pages, category_id) VALUES ('X', 'Y', -1, 1)"))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void uniqueConstraintRejectsDuplicateCategoryName() {
        assertThatThrownBy(() -> jdbc.update("INSERT INTO categories (name) VALUES ('Poetry')"))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @Transactional(propagation = org.springframework.transaction.annotation.Propagation.NOT_SUPPORTED)
    void transactionIsRolledBackCompletelyOnError() {
        Long before = jdbc.queryForObject("SELECT COUNT(*) FROM books", Long.class);
        TransactionTemplate tx = new TransactionTemplate(txManager);

        assertThatThrownBy(() -> tx.executeWithoutResult(status -> {
            jdbc.update("INSERT INTO books (title, author, category_id) VALUES ('Part 1', 'A', 1)");
            jdbc.update("INSERT INTO books (title, author, category_id) VALUES ('Part 2', 'B', 999)"); // fails
        })).isInstanceOf(DataIntegrityViolationException.class);

        Long after = jdbc.queryForObject("SELECT COUNT(*) FROM books", Long.class);
        assertThat(after).isEqualTo(before); // 'Part 1' was rolled back too
    }
}
