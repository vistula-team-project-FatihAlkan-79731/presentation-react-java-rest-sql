package com.example.bookshelf.book;

/** JSON returned for a book. The category name comes from the JOIN with categories. */
public record BookResponse(Long id, String title, String author, Integer publicationYear, Integer pages,
        Long categoryId, String categoryName) {

    static BookResponse from(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getPublicationYear(),
                book.getPages(), book.getCategory().getId(), book.getCategory().getName());
    }
}
