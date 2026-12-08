package com.example.bookshelf.category;

/** JSON returned by GET /api/categories. */
public record CategoryResponse(Long id, String name, String description, Long bookCount) {
}
