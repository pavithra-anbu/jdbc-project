package com.jdbc.service;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;

import java.time.LocalDate;
import java.util.List;

/**
 * Business-facing contract for student operations. This sits between the
 * Main/App layer and the repository layer - App should never talk to the
 * repository directly.
 */
public interface StudentService {

    void addStudent(StudentDTO studentDTO) throws DuplicateStudentException;

    StudentDTO getStudentById(int id) throws StudentNotFoundException;

    void updateCourseDetails(int id, StudentDTO courseDetails) throws StudentNotFoundException;

    void deleteStudent(int id) throws StudentNotFoundException;

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentByEmailAndDate(String emailId, LocalDate enrollmentDate) throws StudentNotFoundException;
}
