package com.jdbc.repository.impl;

import com.jdbc.connection.DBConnectionUtil;
import com.jdbc.dto.StudentDTO;
import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;
import com.jdbc.repository.StudentRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC-backed implementation of {@link StudentRepository}.
 *
 * Rules followed throughout this class:
 *  - Only PreparedStatement is used, never raw Statement (prevents SQL injection).
 *  - Connection / PreparedStatement / ResultSet are always opened in try-with-resources
 *    so they are closed deterministically, even on exceptions (no leaks).
 *  - SQLException is caught here and translated into the meaningful custom exceptions
 *    the rest of the application understands (DuplicateStudentException, StudentNotFoundException),
 *    or rethrown wrapped in a RuntimeException for truly unexpected DB failures.
 */
public class StudentRepositoryImpl implements StudentRepository {

    private static final String INSERT_SQL =
            "INSERT INTO student (id, first_name, last_name, gender, city, state, mobile_number, " +
            "email_id, course_id, course_name, enrollment_date, course_type, grade) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM student WHERE id = ?";

    private static final String UPDATE_COURSE_SQL =
            "UPDATE student SET course_id = ?, course_name = ?, enrollment_date = ?, " +
            "course_type = ?, grade = ? WHERE id = ?";

    private static final String DELETE_SQL =
            "DELETE FROM student WHERE id = ?";

    private static final String SELECT_ALL_SQL =
            "SELECT * FROM student";

    private static final String SELECT_BY_EMAIL_AND_DATE_SQL =
            "SELECT * FROM student WHERE email_id = ? AND enrollment_date = ?";

    private final DBConnectionUtil dbConnectionUtil = DBConnectionUtil.getInstance();

    @Override
    public void addStudent(StudentDTO dto) throws DuplicateStudentException {
        try (Connection connection = dbConnectionUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, dto.getId());
            ps.setString(2, dto.getFirstName());
            ps.setString(3, dto.getLastName());
            ps.setString(4, dto.getGender().name());
            ps.setString(5, dto.getCity());
            ps.setString(6, dto.getState());
            ps.setString(7, dto.getMobileNumber());
            ps.setString(8, dto.getEmailId());
            ps.setInt(9, dto.getCourseId());
            ps.setString(10, dto.getCourseName());
            ps.setDate(11, java.sql.Date.valueOf(dto.getEnrollmentDate()));
            ps.setString(12, dto.getCourseType().name());
            ps.setString(13, dto.getGrade().name());

            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            // Fired on duplicate primary key (id) or duplicate unique email_id
            throw new DuplicateStudentException(
                    "A student with id " + dto.getId() + " or email " + dto.getEmailId() + " already exists.", e);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add student due to a database error.", e);
        }
    }

    @Override
    public StudentDTO getStudentById(int id) throws StudentNotFoundException {
        try (Connection connection = dbConnectionUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
            throw new StudentNotFoundException("No student found with id: " + id);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch student due to a database error.", e);
        }
    }

    @Override
    public void updateCourseDetails(int id, StudentDTO courseDetails) throws StudentNotFoundException {
        // First make sure the student exists, so we can throw a meaningful exception
        // rather than silently updating zero rows.
        getStudentById(id);

        try (Connection connection = dbConnectionUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_COURSE_SQL)) {

            ps.setInt(1, courseDetails.getCourseId());
            ps.setString(2, courseDetails.getCourseName());
            ps.setDate(3, java.sql.Date.valueOf(courseDetails.getEnrollmentDate()));
            ps.setString(4, courseDetails.getCourseType().name());
            ps.setString(5, courseDetails.getGrade().name());
            ps.setInt(6, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update course details due to a database error.", e);
        }
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {
        // Ensure the student exists before attempting the delete.
        getStudentById(id);

        try (Connection connection = dbConnectionUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete student due to a database error.", e);
        }
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<StudentDTO> students = new ArrayList<>();

        try (Connection connection = dbConnectionUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch students due to a database error.", e);
        }

        return students;
    }

    @Override
    public StudentDTO getStudentByEmailAndDate(String emailId, LocalDate enrollmentDate)
            throws StudentNotFoundException {

        try (Connection connection = dbConnectionUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_BY_EMAIL_AND_DATE_SQL)) {

            ps.setString(1, emailId);
            ps.setDate(2, java.sql.Date.valueOf(enrollmentDate));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
            throw new StudentNotFoundException(
                    "No student found with email '" + emailId + "' and enrollment date " + enrollmentDate);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch student due to a database error.", e);
        }
    }

    /**
     * Maps the current row of a ResultSet to a StudentDTO.
     */
    private StudentDTO mapRow(ResultSet rs) throws SQLException {
        StudentDTO dto = new StudentDTO();
        dto.setId(rs.getInt("id"));
        dto.setFirstName(rs.getString("first_name"));
        dto.setLastName(rs.getString("last_name"));
        dto.setGender(Gender.fromString(rs.getString("gender")));
        dto.setCity(rs.getString("city"));
        dto.setState(rs.getString("state"));
        dto.setMobileNumber(rs.getString("mobile_number"));
        dto.setEmailId(rs.getString("email_id"));
        dto.setCourseId(rs.getInt("course_id"));
        dto.setCourseName(rs.getString("course_name"));

        java.sql.Date enrollmentDate = rs.getDate("enrollment_date");
        dto.setEnrollmentDate(enrollmentDate != null ? enrollmentDate.toLocalDate() : null);

        String courseType = rs.getString("course_type");
        dto.setCourseType(courseType != null ? CourseType.fromString(courseType) : null);

        String grade = rs.getString("grade");
        dto.setGrade(grade != null ? Grade.fromString(grade) : null);

        return dto;
    }
}
