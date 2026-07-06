# Student Enrollment & Course Management System (JDBC Console App)

A console-based Java application that manages student records and their course
enrollments using **pure JDBC** (no Spring/Hibernate), following a layered
architecture: DTO -> Repository -> Service -> Util -> Main.

## Tech Stack
- Java 17 (Core + JDBC)
- MySQL 8.x
- Maven

## Package Structure
```
com.jdbc.dto              -> StudentDTO
com.jdbc.enums             -> Gender, CourseType, Grade
com.jdbc.exception         -> StudentNotFoundException, DuplicateStudentException
com.jdbc.connection        -> DBConnectionUtil (singleton JDBC connection factory)
com.jdbc.repository        -> StudentRepository (interface)
com.jdbc.repository.impl   -> StudentRepositoryImpl (JDBC implementation)
com.jdbc.service           -> StudentService (interface)
com.jdbc.service.impl      -> StudentServiceImpl
com.jdbc.util              -> InputUtil
com.jdbc.main               -> App (main class)
```

## 1. Database Setup

Start MySQL and run the provided script:

```bash
mysql -u root -p < sql/create_student_table.sql
```

This creates the `student_db` database and the `student` table.

## 2. Configure Database Credentials

Edit `src/main/resources/config.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC
db.username=root
db.password=your_password_here
db.driver=com.mysql.cj.jdbc.Driver
```

## 3. Build

```bash
mvn clean package
```

This produces a runnable, dependency-bundled jar at:
```
target/student-enrollment-jdbc.jar
```

## 4. Run

```bash
java -jar target/student-enrollment-jdbc.jar
```

## 5. Using the App

You'll see a menu:
```
1. Add new student with course enrollment
2. Fetch student details by student id
3. Update course details of a student
4. Delete a student record
5. Fetch all students
6. Fetch student by email id and enrollment date
7. Exit
```

- Enum fields (Gender, Course Type, Grade) are validated against the enum values
  and will keep re-prompting until a valid value is entered.
- Dates must be entered in `dd-MM-yyyy` format (e.g. `05-07-2026`).
- Adding a student with an existing id (or duplicate email) raises a
  `DuplicateStudentException` with a friendly message.
- Looking up / updating / deleting a non-existent id raises a
  `StudentNotFoundException` with a friendly message.

## Notes on Design

- **DBConnectionUtil** is a singleton that loads DB config once and hands out a
  new `Connection` per call, so each repository method can manage its own
  connection lifecycle in a try-with-resources block.
- **StudentRepositoryImpl** uses `PreparedStatement` exclusively and wraps all
  resources (Connection/PreparedStatement/ResultSet) in try-with-resources.
- **InputUtil** is the only class that touches `Scanner` - Service and
  Repository layers never read console input directly.
- **App** only wires input -> service calls -> output; it contains no SQL and
  no validation logic itself.
