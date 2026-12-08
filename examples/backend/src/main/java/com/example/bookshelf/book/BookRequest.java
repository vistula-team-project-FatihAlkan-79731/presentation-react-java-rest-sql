package com.example.bookshelf.book;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** JSON body of POST /api/books and PUT /api/books/{id}. */
public record BookRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title can have at most 200 characters")
        String title,

        @NotBlank(message = "Author is required")
        @Size(max = 100, message = "Author can have at most 100 characters")
        String author,

        @Min(value = 0, message = "Year cannot be negative")
        @Max(value = 2100, message = "Year cannot be later than 2100")
        Integer publicationYear,

        @Positive(message = "Pages must be a positive number")
        Integer pages,

        @NotNull(message = "Category is required")
        Long categoryId) {
}
