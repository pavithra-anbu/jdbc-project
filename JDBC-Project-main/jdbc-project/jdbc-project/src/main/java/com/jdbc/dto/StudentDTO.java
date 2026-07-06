package com.jdbc.dto;

import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Plain data holder representing a row in the `student` table.
 * Carries both personal details and the course enrollment details
 * for that student.
 */
public class StudentDTO {

    private int id;
    private String firstName;
    private String lastName;
    private Gender gender;
    private String city;
    private String state;
    private String mobileNumber;
    private String emailId;
    private int courseId;
    private String courseName;
    private LocalDate enrollmentDate;
    private CourseType courseType;
    private Grade grade;

    public StudentDTO() {
    }

    public StudentDTO(int id, String firstName, String lastName, Gender gender, String city,
                       String state, String mobileNumber, String emailId, int courseId,
                       String courseName, LocalDate enrollmentDate, CourseType courseType, Grade grade) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.city = city;
        this.state = state;
        this.mobileNumber = mobileNumber;
        this.emailId = emailId;
        this.courseId = courseId;
        this.courseName = courseName;
        this.enrollmentDate = enrollmentDate;
        this.courseType = courseType;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public CourseType getCourseType() {
        return courseType;
    }

    public void setCourseType(CourseType courseType) {
        this.courseType = courseType;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StudentDTO)) return false;
        StudentDTO that = (StudentDTO) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "\n----------------------------------------" +
                "\nStudent ID       : " + id +
                "\nName             : " + firstName + " " + lastName +
                "\nGender           : " + gender +
                "\nCity, State      : " + city + ", " + state +
                "\nMobile           : " + mobileNumber +
                "\nEmail            : " + emailId +
                "\nCourse ID        : " + courseId +
                "\nCourse Name      : " + courseName +
                "\nEnrollment Date  : " + enrollmentDate +
                "\nCourse Type      : " + courseType +
                "\nGrade            : " + grade +
                "\n----------------------------------------";
    }
}
