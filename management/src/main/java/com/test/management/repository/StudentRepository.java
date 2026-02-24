package com.test.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.management.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByFirstNameContainingIgnoreCase(String keyword);
    List<Student> findByLastNameContainingIgnoreCase(String keyword);
    List<Student> findByEmailContainingIgnoreCase(String keyword);
}

