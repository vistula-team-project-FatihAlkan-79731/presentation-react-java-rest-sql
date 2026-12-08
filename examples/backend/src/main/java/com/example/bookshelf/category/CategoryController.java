package com.example.bookshelf.category;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookshelf.book.BookRepository;
import com.example.bookshelf.common.ConflictException;
import com.example.bookshelf.common.NotFoundException;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryRepository categories;
    private final BookRepository books;

    public CategoryController(CategoryRepository categories, BookRepository books) {
        this.categories = categories;
        this.books = books;
    }

    /** GET /api/categories - all categories with the number of books (200). */
    @GetMapping
    public List<CategoryResponse> list() {
        return categories.findAllWithBookCount();
    }

    /** POST /api/categories - 201 Created, 400 invalid, 409 name already used. */
    @PostMapping
    @Transactional
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request) {
        String name = request.name().trim();
        if (categories.existsByNameIgnoreCase(name)) {
            throw new ConflictException("Category '" + name + "' already exists");
        }
        Category saved = categories.save(new Category(name, request.description()));
        return ResponseEntity.created(URI.create("/api/categories/" + saved.getId()))
                .body(new CategoryResponse(saved.getId(), saved.getName(), saved.getDescription(), 0L));
    }

    /** DELETE /api/categories/{id} - 204, 404, or 409 when books still use the category. */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Category category = categories.findById(id)
                .orElseThrow(() -> new NotFoundException("Category " + id + " was not found"));
        long used = books.countByCategoryId(id);
        if (used > 0) {
            throw new ConflictException("Category '" + category.getName() + "' still has " + used
                    + " book(s). Move or delete them first.");
        }
        categories.delete(category);
        return ResponseEntity.noContent().build();
    }
}
