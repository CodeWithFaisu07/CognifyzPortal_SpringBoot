package com.cognifyz.studentportal.exception;

/**
 * Thrown when a student is not found in the repository.
 * Mapped to HTTP 404 by GlobalExceptionHandler.
 */
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(String message) {
        super(message);
    }
}
