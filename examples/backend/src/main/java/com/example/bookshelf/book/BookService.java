package com.example.bookshelf.book;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bookshelf.category.Category;
import com.example.bookshelf.category.CategoryRepository;
import com.example.bookshelf.common.NotFoundException;

/** Business logic for books. Every public method runs in one database transaction. */
@Service
@Transactional
public class BookService {

    private final BookRepository books;
    private final CategoryRepository categories;

    public BookService(BookRepository books, CategoryRepository categories) {
        this.books = books;
        this.categories = categories;
    }

    @Transactional(readOnly = true)
    public List<BookResponse> search(Long categoryId, String q) {
        String text = q == null ? "" : q.trim().toLowerCase();
        return books.search(categoryId, text).stream().map(BookResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public BookResponse get(Long id) {
        return BookResponse.from(findBook(id));
    }

    public BookResponse create(BookRequest request) {
        Book book = new Book(request.title().trim(), request.author().trim(), request.publicationYear(),
                request.pages(), findCategory(request.categoryId()));
        return BookResponse.from(books.save(book));
    }

    public BookResponse update(Long id, BookRequest request) {
        Book book = findBook(id);
        book.setTitle(request.title().trim());
        book.setAuthor(request.author().trim());
        book.setPublicationYear(request.publicationYear());
        book.setPages(request.pages());
        book.setCategory(findCategory(request.categoryId()));
        return BookResponse.from(book); // saved automatically when the transaction commits
    }

    public void delete(Long id) {
        books.delete(findBook(id));
    }

    private Book findBook(Long id) {
        return books.findWithCategory(id).orElseThrow(() -> new NotFoundException("Book " + id + " was not found"));
    }

    private Category findCategory(Long id) {
        return categories.findById(id)
                .orElseThrow(() -> new NotFoundException("Category " + id + " was not found"));
    }
}
