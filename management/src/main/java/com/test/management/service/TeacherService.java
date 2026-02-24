package com.test.management.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.test.management.entity.Student;
import com.test.management.entity.Teacher;

public interface TeacherService {
    List<Teacher> getAllTeachers();
    Teacher saveTeacher(Teacher teacher);
    Teacher getTeacherById(Long id);
    Teacher updateTeacher(Teacher teacher);
    void deleteTeacherById(Long id);
    
	Page<Teacher> getAllTeachers(Pageable pageable);
	List<Teacher> searchTeachers(String keyword);
	
	


}
