package com.jdbc.enums;

/**
 * Represents the mode in which a course is delivered.
 */
public enum CourseType {
    ONLINE,
    OFFLINE,
    HYBRID;

    public static CourseType fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Course type cannot be null");
        }
        return CourseType.valueOf(value.trim().toUpperCase());
    }
}
