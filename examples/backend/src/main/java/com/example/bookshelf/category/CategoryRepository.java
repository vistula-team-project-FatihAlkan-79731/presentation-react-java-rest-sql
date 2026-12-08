package com.example.bookshelf.category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);

    /**
     * Every category with its number of books.
     * LEFT JOIN keeps categories that have no books (count = 0).
     * SQL: SELECT c.id, c.name, c.description, COUNT(b.id) FROM categories c
     *      LEFT JOIN books b ON b.category_id = c.id GROUP BY c.id, c.name, c.description ORDER BY c.name
     */
    @Query("""
            select new com.example.bookshelf.category.CategoryResponse(c.id, c.name, c.description, count(b.id))
            from Category c left join Book b on b.category = c
            group by c.id, c.name, c.description
            order by c.name
            """)
    List<CategoryResponse> findAllWithBookCount();
}
