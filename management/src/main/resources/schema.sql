CREATE TABLE student (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100)
);

INSERT INTO student (first_name, last_name, email)
VALUES ('Ritik', 'Rawat', 'ritik@gmail.com'),
       ('Karan', 'Rawat', 'karan@gmail.com'),
       ('Ankit', 'Rawat', 'ankit@gmail.com');
TRUNCATE TABLE student;
--//to reset the table

-- ============================
-- Database schema for User, Student, Teacher
-- ============================

-- Drop tables if they exist (for clean setup)
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS teachers;
DROP TABLE IF EXISTS users;

-- ============================
-- User table (for authentication)
-- ============================
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- ============================
-- Teacher table
-- ============================
CREATE TABLE teachers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

-- ============================
-- Student table
-- ============================
CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    teacher_id BIGINT,
    CONSTRAINT fk_teacher FOREIGN KEY (teacher_id) REFERENCES teachers(id)
);

-- ============================
-- Seed Users (passwords should be BCrypt encoded in real use)
-- ============================
INSERT INTO users (username, password, role) VALUES
('admin', '$2a$10$abcdefghijklmnopqrstuv', 'ADMIN'),   -- replace with BCrypt hash
('teacher1', '$2a$10$abcdefghijklmnopqrstuv', 'TEACHER'),
('student1', '$2a$10$abcdefghijklmnopqrstuv', 'STUDENT');

-- ============================
-- Seed Teachers
-- ============================
INSERT INTO teachers (first_name, last_name, email) VALUES
('John', 'Doe', 'john.doe@example.com'),
('Jane', 'Smith', 'jane.smith@example.com');

-- ============================
-- Seed Students
-- ============================
INSERT INTO students (first_name, last_name, email, teacher_id) VALUES
('Alice', 'Brown', 'alice.brown@example.com', 1),
('Bob', 'White', 'bob.white@example.com', 2);
