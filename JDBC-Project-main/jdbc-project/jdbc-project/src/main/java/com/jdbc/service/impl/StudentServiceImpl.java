package com.jdbc.service.impl;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;
import com.jdbc.repository.StudentRepository;
import com.jdbc.repository.impl.StudentRepositoryImpl;
import com.jdbc.service.StudentService;

import java.time.LocalDate;
import java.util.List;

/**
 * Default implementation of {@link StudentService}.
 * Contains any business rules that sit above plain persistence; for this
 * project the rules are light, so most calls simply delegate to the repository.
 */
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }

    // Allows a different repository implementation to be injected (e.g. for testing).
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void addStudent(StudentDTO studentDTO) throws DuplicateStudentException {
        studentRepository.addStudent(studentDTO);
    }

    @Override
    public StudentDTO getStudentById(int id) throws StudentNotFoundException {
        return studentRepository.getStudentById(id);
    }

    @Override
    public void updateCourseDetails(int id, StudentDTO courseDetails) throws StudentNotFoundException {
        studentRepository.updateCourseDetails(id, courseDetails);
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {
        studentRepository.deleteStudent(id);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return studentRepository.getAllStudents();
    }

    @Override
    public StudentDTO getStudentByEmailAndDate(String emailId, LocalDate enrollmentDate)
            throws StudentNotFoundException {
        return studentRepository.getStudentByEmailAndDate(emailId, enrollmentDate);
    }
}
