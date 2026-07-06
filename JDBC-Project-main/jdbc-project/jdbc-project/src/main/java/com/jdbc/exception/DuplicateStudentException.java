package com.jdbc.exception;

/**
 * Thrown when attempting to insert a student whose id (or unique email)
 * already exists in the database.
 */
public class DuplicateStudentException extends Exception {

    public DuplicateStudentException(String message) {
        super(message);
    }

    public DuplicateStudentException(String message, Throwable cause) {
        super(message, cause);
    }
}
