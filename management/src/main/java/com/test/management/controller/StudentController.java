package com.test.management.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test.management.entity.Student;
import com.test.management.entity.Teacher;
import com.test.management.service.StudentService;
import com.test.management.service.TeacherService;

@Controller
public class StudentController {
	private StudentService studentService;
	public TeacherService teacherService;

	public StudentController(StudentService studentService, TeacherService teacherService) {
		super();
		this.studentService = studentService;
		this.teacherService = teacherService;
	}

//	@GetMapping("/students")
//	public String listStudents(Model model) {
//		model.addAttribute("students", studentService.getAllStudents());
//		
//		return "students";
//	}

	@GetMapping("/students/new")
	public String CreateStudentForm(Model model) {
		Student student = new Student();
		model.addAttribute("student", student);
		model.addAttribute("teachers", teacherService.getAllTeachers());
		return "create_student";
	}

	@PostMapping("/students")
	public String saveStudent(@Valid @ModelAttribute("student") Student student, BindingResult result, Model model,RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			model.addAttribute("teachers", teacherService.getAllTeachers()); // reload dropdown
			return "create_student"; // back to form with errors
		}
		studentService.saveStudent(student);
		redirectAttributes.addFlashAttribute("successMessage", "Student created successfully!");
		return "redirect:/students";
	}

	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable Long id, Model model) {
		model.addAttribute("student", studentService.getStudentById(id));
		model.addAttribute("teachers", teacherService.getAllTeachers());
		return "edit_student";
	}

	@PostMapping("/students/{id}")
	public String updateStudent(@PathVariable Long id, @ModelAttribute("student") Student student, Model model,RedirectAttributes redirectAttributes) {
		Student existingStudent = studentService.getStudentById(id);
		existingStudent.setId(id);
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());
		existingStudent.setTeacher(student.getTeacher());
		studentService.updateStudent(existingStudent);
		redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully!");
		return "redirect:/students";
	}

	@GetMapping("/student/{id}")
	public String deleteStudent(@PathVariable Long id,RedirectAttributes redirectAttributes) {
		studentService.deleteStudentById(id);
		redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully!");
		return "redirect:/students";
	}

	@GetMapping("/students/search")
	public String searchStudents(@RequestParam("keyword") String keyword, Model model) {
		model.addAttribute("students", studentService.searchStudents(keyword));
		model.addAttribute("keyword", keyword);
		return "students";
	}

	@GetMapping("/students")
	public String listStudents(Model model, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size) {
		Page<Student> studentPage = studentService.getAllStudents(PageRequest.of(page, size));
		model.addAttribute("students", studentPage.getContent());
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", studentPage.getTotalPages());
		model.addAttribute("size", size);
		return "students";
	}

	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		long studentCount = studentService.getAllStudents().size();
		long teacherCount = teacherService.getAllTeachers().size();

		long assignedStudents = studentService.getAllStudents().stream().filter(s -> s.getTeacher() != null).count();
		long unassignedStudents = studentCount - assignedStudents;

		model.addAttribute("studentCount", studentCount);
		model.addAttribute("teacherCount", teacherCount);
		model.addAttribute("assignedStudents", assignedStudents);
		model.addAttribute("unassignedStudents", unassignedStudents);

		 List<Student> recentStudents = studentService.getAllStudents().stream()
		    .sorted(Comparator.comparing(Student::getId).reversed()) 
		    .limit(5)
		    .collect(Collectors.toList()); 
		 model.addAttribute("recentStudents",recentStudents);  
		 List<Teacher> recentTeachers = teacherService.getAllTeachers().stream()
		     .sorted(Comparator.comparing(Teacher::getId).reversed()) 
		     .limit(5)
		     .collect(Collectors.toList()); 
		 model.addAttribute("recentTeachers",recentTeachers);

		return "dashboard";
	}
	@PostMapping("/students/import")
	public String importCSV(@RequestParam("file") MultipartFile file) {
	    try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
	        String line;
	        boolean firstLine = true;
	        while ((line = br.readLine()) != null) {
	            if (firstLine) { // skip header row
	                firstLine = false;
	                continue;
	            }
	            String[] data = line.split(",");
	            if (data.length >= 3) {
	                Student student = new Student();
	                student.setFirstName(data[0].trim());
	                student.setEmail(data[1].trim());
	                student.setLastName(data[2].trim());
	                studentService.saveStudent(student);

	            }
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    return "redirect:/students";
	}
	
	@GetMapping("/students/export")
	public void exportToCSV(HttpServletResponse response) throws IOException {
	    response.setContentType("text/csv");
	    response.setHeader("Content-Disposition", "attachment; filename=students.csv");

	    List<Student> students = studentService.getAllStudents();
	    PrintWriter writer = response.getWriter();

	    // Header row
	    writer.println("ID,Name,Email,lastName");

	    // Data rows
	    for (Student s : students) {
	        writer.println(s.getId() + "," + s.getFirstName() + "," + s.getLastName() + "," +s.getEmail() );
	    }
	    
	    writer.flush();
	    writer.close();
	}



}
