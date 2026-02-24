package com.test.management.service.Impl;

import org.springframework.data.domain.Pageable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.test.management.entity.Student;
import com.test.management.repository.StudentRepository;
import com.test.management.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	
	private StudentRepository studentRepository;

	public StudentServiceImpl(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}

	@Override
	public List<Student> getAllStudents(){
		return studentRepository.findAll();
	}
	
	@Override
	public Student saveStudent(Student student){
		return studentRepository.save(student);
	}
	@Override
	public Student getStudentById(Long id){
		return studentRepository.findById(id).get();
	}
	@Override
	public Student updateStudent(Student student){
		return studentRepository.save(student);
	}
	
	@Override
	public void deleteStudentById(Long id){
		 studentRepository.deleteById(id);
	}
	@Override
	public List<Student> searchStudents(String keyword) {
	    return studentRepository.findByFirstNameContainingIgnoreCase(keyword);
	}
	

	@Override
	public Page<Student> getAllStudents(Pageable pageable) {
		// TODO Auto-generated method stub
		return studentRepository.findAll(pageable);
	}


}
