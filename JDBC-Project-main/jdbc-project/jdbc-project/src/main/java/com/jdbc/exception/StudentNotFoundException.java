package com.jdbc.exception;

/**
 * Thrown when a student lookup (by id, or by email + enrollment date) fails
 * to find a matching record.
 */
public class StudentNotFoundException extends Exception {

    public StudentNotFoundException(String message) {
        super(message);
    }

    public StudentNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
