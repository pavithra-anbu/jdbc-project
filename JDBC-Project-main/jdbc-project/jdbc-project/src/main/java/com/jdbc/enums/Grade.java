package com.jdbc.enums;

/**
 * Represents the grade scored by a student in a course.
 */
public enum Grade {
    A,
    B,
    C,
    D,
    E,
    F;

    public static Grade fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Grade cannot be null");
        }
        return Grade.valueOf(value.trim().toUpperCase());
    }
}
