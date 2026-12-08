package com.example.bookshelf.common;

/** Turned into 404 Not Found by {@link ApiExceptionHandler}. */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
