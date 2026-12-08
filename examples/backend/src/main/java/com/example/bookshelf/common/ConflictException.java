package com.example.bookshelf.common;

/** Turned into 409 Conflict by {@link ApiExceptionHandler}. */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
