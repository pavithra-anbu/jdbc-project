package com.jdbc.main;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;
import com.jdbc.service.StudentService;
import com.jdbc.service.impl.StudentServiceImpl;
import com.jdbc.util.InputUtil;

import java.time.LocalDate;
import java.util.List;


public class App {

    private static final StudentService studentService = new StudentServiceImpl();

    public static void main(String[] args) {
        InputUtil.print("=========================================");
        InputUtil.print(" Student Enrollment & Course Management ");
        InputUtil.print("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputUtil.readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> handleAddStudent();
                case 2 -> handleGetStudentById();
                case 3 -> handleUpdateCourseDetails();
                case 4 -> handleDeleteStudent();
                case 5 -> handleGetAllStudents();
                case 6 -> handleGetStudentByEmailAndDate();
                case 7 -> {
                    InputUtil.print("Exiting application. Goodbye!");
                    running = false;
                }
                default -> InputUtil.print("Invalid choice. Please select a number between 1 and 7.");
            }
        }
    }

    private static void printMenu() {
        InputUtil.print("\n----------------- MENU -----------------");
        InputUtil.print("1. Add new student with course enrollment");
        InputUtil.print("2. Fetch student details by student id");
        InputUtil.print("3. Update course details of a student");
        InputUtil.print("4. Delete a student record");
        InputUtil.print("5. Fetch all students");
        InputUtil.print("6. Fetch student by email id and enrollment date");
        InputUtil.print("7. Exit");
        InputUtil.print("-----------------------------------------");
    }

    private static void handleAddStudent() {
        InputUtil.print("\n-- Add New Student --");
        int id = InputUtil.readInt("Student ID: ");
        String firstName = InputUtil.readNonEmptyString("First Name: ");
        String lastName = InputUtil.readNonEmptyString("Last Name: ");
        var gender = InputUtil.readGender("Gender");
        String city = InputUtil.readNonEmptyString("City: ");
        String state = InputUtil.readNonEmptyString("State: ");
        String mobile = InputUtil.readNonEmptyString("Mobile Number: ");
        String email = InputUtil.readNonEmptyString("Email ID: ");
        int courseId = InputUtil.readInt("Course ID: ");
        String courseName = InputUtil.readNonEmptyString("Course Name: ");
        LocalDate enrollmentDate = InputUtil.readDate("Enrollment Date");
        var courseType = InputUtil.readCourseType("Course Type");
        var grade = InputUtil.readGrade("Grade");

        StudentDTO studentDTO = new StudentDTO(id, firstName, lastName, gender, city, state,
                mobile, email, courseId, courseName, enrollmentDate, courseType, grade);

        try {
            studentService.addStudent(studentDTO);
            InputUtil.print("Student added successfully!");
        } catch (DuplicateStudentException e) {
            InputUtil.print("Error: " + e.getMessage());
        }
    }

    private static void handleGetStudentById() {
        InputUtil.print("\n-- Fetch Student By ID --");
        int id = InputUtil.readInt("Student ID: ");
        try {
            StudentDTO studentDTO = studentService.getStudentById(id);
            InputUtil.print(studentDTO.toString());
        } catch (StudentNotFoundException e) {
            InputUtil.print("Error: " + e.getMessage());
        }
    }

    private static void handleUpdateCourseDetails() {
        InputUtil.print("\n-- Update Course Details --");
        int id = InputUtil.readInt("Student ID: ");
        int courseId = InputUtil.readInt("New Course ID: ");
        String courseName = InputUtil.readNonEmptyString("New Course Name: ");
        LocalDate enrollmentDate = InputUtil.readDate("New Enrollment Date");
        var courseType = InputUtil.readCourseType("New Course Type");
        var grade = InputUtil.readGrade("New Grade");

        StudentDTO courseDetails = new StudentDTO();
        courseDetails.setCourseId(courseId);
        courseDetails.setCourseName(courseName);
        courseDetails.setEnrollmentDate(enrollmentDate);
        courseDetails.setCourseType(courseType);
        courseDetails.setGrade(grade);

        try {
            studentService.updateCourseDetails(id, courseDetails);
            InputUtil.print("Course details updated successfully!");
        } catch (StudentNotFoundException e) {
            InputUtil.print("Error: " + e.getMessage());
        }
    }

    private static void handleDeleteStudent() {
        InputUtil.print("\n-- Delete Student --");
        int id = InputUtil.readInt("Student ID: ");
        try {
            studentService.deleteStudent(id);
            InputUtil.print("Student deleted successfully!");
        } catch (StudentNotFoundException e) {
            InputUtil.print("Error: " + e.getMessage());
        }
    }

    private static void handleGetAllStudents() {
        InputUtil.print("\n-- All Students --");
        List<StudentDTO> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            InputUtil.print("No students found.");
        } else {
            students.forEach(s -> InputUtil.print(s.toString()));
        }
    }

    private static void handleGetStudentByEmailAndDate() {
        InputUtil.print("\n-- Fetch Student By Email & Enrollment Date --");
        String email = InputUtil.readNonEmptyString("Email ID: ");
        LocalDate enrollmentDate = InputUtil.readDate("Enrollment Date");
        try {
            StudentDTO studentDTO = studentService.getStudentByEmailAndDate(email, enrollmentDate);
            InputUtil.print(studentDTO.toString());
        } catch (StudentNotFoundException e) {
            InputUtil.print("Error: " + e.getMessage());
        }
    }
}
