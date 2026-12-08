package com.example.bookshelf.book;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Books with their category in ONE query (JOIN FETCH avoids the N+1 problem).
     * categoryId = null means "all categories", q = "" means "no text filter".
     */
    @Query("""
            select b from Book b join fetch b.category c
            where (:categoryId is null or c.id = :categoryId)
              and (:q = '' or lower(b.title) like concat('%', :q, '%')
                           or lower(b.author) like concat('%', :q, '%'))
            order by b.title
            """)
    List<Book> search(@Param("categoryId") Long categoryId, @Param("q") String q);

    @Query("select b from Book b join fetch b.category where b.id = :id")
    Optional<Book> findWithCategory(@Param("id") Long id);

    long countByCategoryId(Long categoryId);

    @Query("select avg(b.publicationYear) from Book b")
    Double averagePublicationYear();

    @Query("select coalesce(sum(b.pages), 0) from Book b")
    Long totalPages();
}
