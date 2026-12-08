package com.example.bookshelf.common;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookshelf.book.BookRepository;
import com.example.bookshelf.category.CategoryRepository;
import com.example.bookshelf.category.CategoryResponse;

/** GET /api/stats - numbers calculated with SQL aggregate functions (COUNT, AVG, SUM). */
@RestController
public class StatsController {

    public record Stats(long totalBooks, long totalCategories, Double averagePublicationYear, long totalPages,
            List<CategoryResponse> booksPerCategory) {
    }

    private final BookRepository books;
    private final CategoryRepository categories;

    public StatsController(BookRepository books, CategoryRepository categories) {
        this.books = books;
        this.categories = categories;
    }

    @GetMapping("/api/stats")
    public Stats stats() {
        Double avg = books.averagePublicationYear();
        return new Stats(books.count(), categories.count(), avg == null ? null : Math.round(avg * 10) / 10.0,
                books.totalPages(), categories.findAllWithBookCount());
    }
}
