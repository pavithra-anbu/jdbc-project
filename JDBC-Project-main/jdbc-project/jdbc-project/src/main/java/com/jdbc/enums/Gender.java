package com.jdbc.enums;

/**
 * Represents the gender of a student.
 * Input from the console is validated against these constants (case-insensitive).
 */
public enum Gender {
    MALE,
    FEMALE,
    OTHER;

    /**
     * Safely converts a raw string to a Gender enum constant.
     *
     * @param value the raw input string
     * @return the matching Gender
     * @throws IllegalArgumentException if the value does not match any constant
     */
    public static Gender fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Gender cannot be null");
        }
        return Gender.valueOf(value.trim().toUpperCase());
    }
}
