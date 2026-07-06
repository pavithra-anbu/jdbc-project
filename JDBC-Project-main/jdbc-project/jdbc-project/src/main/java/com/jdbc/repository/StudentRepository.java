package com.jdbc.repository;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;

import java.time.LocalDate;
import java.util.List;

/**
 * Data-access contract for student records.
 * Implementations are expected to talk to the database using JDBC only.
 */
public interface StudentRepository {

    /**
     * Persists a new student record.
     *
     * @throws DuplicateStudentException if a student with the same id already exists
     */
    void addStudent(StudentDTO studentDTO) throws DuplicateStudentException;

    /**
     * Fetches a student by primary key.
     *
     * @throws StudentNotFoundException if no student with that id exists
     */
    StudentDTO getStudentById(int id) throws StudentNotFoundException;

    /**
     * Updates only the course-related columns (course id, name, enrollment date,
     * course type, grade) of an existing student.
     *
     * @throws StudentNotFoundException if no student with that id exists
     */
    void updateCourseDetails(int id, StudentDTO courseDetails) throws StudentNotFoundException;

    /**
     * Deletes a student record by id.
     *
     * @throws StudentNotFoundException if no student with that id exists
     */
    void deleteStudent(int id) throws StudentNotFoundException;

    /**
     * Returns every student record currently stored.
     */
    List<StudentDTO> getAllStudents();

    /**
     * Fetches a student that matches both the given email id and enrollment date.
     *
     * @throws StudentNotFoundException if no such student exists
     */
    StudentDTO getStudentByEmailAndDate(String emailId, LocalDate enrollmentDate) throws StudentNotFoundException;
}
