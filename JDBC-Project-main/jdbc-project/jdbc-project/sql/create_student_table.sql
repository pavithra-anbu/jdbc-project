-- ---------------------------------------------------
-- Student Enrollment & Course Management System
-- Database: student_db
-- ---------------------------------------------------

CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

DROP TABLE IF EXISTS student;

CREATE TABLE student (
    id              INT PRIMARY KEY,
    first_name      VARCHAR(50)  NOT NULL,
    last_name       VARCHAR(50)  NOT NULL,
    gender          VARCHAR(10)  NOT NULL,
    city            VARCHAR(50),
    state           VARCHAR(50),
    mobile_number   VARCHAR(15),
    email_id        VARCHAR(100) UNIQUE NOT NULL,
    course_id       INT,
    course_name     VARCHAR(50),
    enrollment_date DATE,
    course_type     VARCHAR(20),
    grade           VARCHAR(5)
);
