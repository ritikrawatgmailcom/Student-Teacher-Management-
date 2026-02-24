package com.test.management.repository;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.test.management.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
	List<Teacher> findByFirstNameContainingIgnoreCase(String keyword);

	List<Teacher> findByLastNameContainingIgnoreCase(String keyword);

	List<Teacher> findByEmailContainingIgnoreCase(String keyword);

}
