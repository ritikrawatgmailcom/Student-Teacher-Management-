Student Management System
=========================

Overview
--------
This is a simple Student Management System built with Spring Boot, Spring Data JPA, Thymeleaf, and Bootstrap.
It demonstrates basic CRUD operations (Create, Read, Update, Delete) for student records.

Quick Start
-----------
1. Download or unzip the project.
2. Run the application:
   - Using Maven: mvn spring-boot:run
   - Or run ManagementApplication from your IDE.
3. Open in browser: http://localhost:8090/students

By default, the app uses H2 in-memory database, so no setup is required.
Sample student data will be available immediately.

Features
--------
- View list of students
- Add new student
- Edit student details
- Delete student
- Responsive UI with Bootstrap

Database Options
----------------
- Default: H2 in-memory (runs out-of-the-box, no installation needed).
- Optional: MySQL (persistent storage). 
  To use MySQL, update application.properties with your database details (e.g. sms database).

Project Structure
-----------------
src/main/java/com/test/management/
 ├── controller/StudentController.java
 ├── entity/Student.java
 ├── repository/StudentRepository.java
 ├── service/StudentService.java
 └── ManagementApplication.java

src/main/resources/templates/
 ├── students.html
 ├── create_student.html
 └── edit_student.html

License
-------
Open-source project for learning purposes.
