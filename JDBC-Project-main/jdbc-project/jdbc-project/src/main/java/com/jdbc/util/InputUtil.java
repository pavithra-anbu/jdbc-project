package com.jdbc.util;

import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Single point of console I/O for the whole application.
 * No other layer (Service/Repository) should call Scanner directly -
 * everything reads/writes through here so validation and retry logic
 * lives in exactly one place.
 */
public final class InputUtil {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private InputUtil() {
    }

    public static void print(String message) {
        System.out.println(message);
    }

    public static void printInline(String message) {
        System.out.print(message);
    }

    public static String readLine(String prompt) {
        printInline(prompt);
        return SCANNER.nextLine().trim();
    }

    /**
     * Reads a non-empty string, retrying recursively until the user provides one.
     */
    public static String readNonEmptyString(String prompt) {
        String value = readLine(prompt);
        if (value.isEmpty()) {
            print("Input cannot be empty. Please try again.");
            return readNonEmptyString(prompt);
        }
        return value;
    }

    /**
     * Reads an integer, retrying recursively on invalid (non-numeric) input.
     */
    public static int readInt(String prompt) {
        String value = readLine(prompt);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            print("'" + value + "' is not a valid number. Please try again.");
            return readInt(prompt);
        }
    }

    /**
     * Reads a date in dd-MM-yyyy format, retrying recursively on a bad format.
     */
    public static LocalDate readDate(String prompt) {
        String value = readLine(prompt + " (dd-MM-yyyy): ");
        try {
            return LocalDate.parse(value, DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            print("'" + value + "' is not a valid date in dd-MM-yyyy format. Please try again.");
            return readDate(prompt);
        }
    }

    /**
     * Reads and validates a Gender value, retrying recursively on invalid input.
     */
    public static Gender readGender(String prompt) {
        String value = readLine(prompt + " (" + enumOptions(Gender.values()) + "): ");
        try {
            return Gender.fromString(value);
        } catch (IllegalArgumentException e) {
            print("'" + value + "' is not a valid gender. Please try again.");
            return readGender(prompt);
        }
    }

    /**
     * Reads and validates a CourseType value, retrying recursively on invalid input.
     */
    public static CourseType readCourseType(String prompt) {
        String value = readLine(prompt + " (" + enumOptions(CourseType.values()) + "): ");
        try {
            return CourseType.fromString(value);
        } catch (IllegalArgumentException e) {
            print("'" + value + "' is not a valid course type. Please try again.");
            return readCourseType(prompt);
        }
    }

    /**
     * Reads and validates a Grade value, retrying recursively on invalid input.
     */
    public static Grade readGrade(String prompt) {
        String value = readLine(prompt + " (" + enumOptions(Grade.values()) + "): ");
        try {
            return Grade.fromString(value);
        } catch (IllegalArgumentException e) {
            print("'" + value + "' is not a valid grade. Please try again.");
            return readGrade(prompt);
        }
    }

    private static String enumOptions(Enum<?>[] values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            sb.append(values[i].name());
            if (i < values.length - 1) {
                sb.append("/");
            }
        }
        return sb.toString();
    }
}
