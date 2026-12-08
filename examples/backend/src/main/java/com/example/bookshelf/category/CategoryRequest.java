package com.example.bookshelf.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** JSON body of POST /api/categories. */
public record CategoryRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 50, message = "Name can have at most 50 characters")
        String name,

        @Size(max = 255, message = "Description can have at most 255 characters")
        String description) {
}
