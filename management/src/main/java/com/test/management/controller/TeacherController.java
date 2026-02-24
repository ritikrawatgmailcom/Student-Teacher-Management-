package com.test.management.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test.management.entity.Teacher;
import com.test.management.service.TeacherService;

@Controller
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    // Create teacher form
    @GetMapping("/teachers/new")
    public String createTeacherForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "create_teacher";
    }

    // Save teacher
    @PostMapping("/teachers")
    public String saveTeacher(@Valid @ModelAttribute("teacher") Teacher teacher,
                              BindingResult result,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "create_teacher"; // back to form with errors
        }
        teacherService.saveTeacher(teacher);
        redirectAttributes.addFlashAttribute("successMessage", "Teacher created successfully!");
        return "redirect:/teachers";
    }

    // Edit teacher form
    @GetMapping("/teachers/edit/{id}")
    public String editTeacherForm(@PathVariable Long id, Model model) {
        model.addAttribute("teacher", teacherService.getTeacherById(id));
        return "edit_teacher";
    }

    // Update teacher
    @PostMapping("/teachers/{id}")
    public String updateTeacher(@PathVariable Long id,
                                @ModelAttribute("teacher") Teacher teacher,
                                RedirectAttributes redirectAttributes) {
        Teacher existingTeacher = teacherService.getTeacherById(id);
        existingTeacher.setFirstName(teacher.getFirstName());
        existingTeacher.setLastName(teacher.getLastName());
        existingTeacher.setEmail(teacher.getEmail());
        teacherService.updateTeacher(existingTeacher);
        redirectAttributes.addFlashAttribute("successMessage", "Teacher updated successfully!");
        return "redirect:/teachers";
    }

    // Delete teacher
    @GetMapping("/teacher/{id}")
    public String deleteTeacher(@PathVariable Long id,
                                RedirectAttributes redirectAttributes) {
        teacherService.deleteTeacherById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Teacher deleted successfully!");
        return "redirect:/teachers";
    }

    @GetMapping("/teachers/search")
	public String searchStudents(@RequestParam("keyword") String keyword, Model model) {
		model.addAttribute("teachers", teacherService.searchTeachers(keyword));
		model.addAttribute("keyword", keyword);
		return "teachers";
	}

    // Separate pagination endpoint
    @GetMapping("/teachers")
    public String listTeachers(Model model,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "5") int size) {
        Page<Teacher> teacherPage = teacherService.getAllTeachers(PageRequest.of(page, size));
        model.addAttribute("teachers", teacherPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", teacherPage.getTotalPages());
        model.addAttribute("size", size);
        return "teachers";
    }

    // Import teachers from CSV
    @PostMapping("/teachers/import")
    public String importCSV(@RequestParam("file") MultipartFile file,
                            RedirectAttributes redirectAttributes) {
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
                    Teacher teacher = new Teacher();
                    teacher.setFirstName(data[0].trim());
                    teacher.setLastName(data[1].trim());
                    teacher.setEmail(data[2].trim());
                    teacherService.saveTeacher(teacher);
                }
            }
            redirectAttributes.addFlashAttribute("successMessage", "Teachers imported successfully!");
        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to import teachers.");
        }
        return "redirect:/teachers";
    }

    // Export teachers to CSV
    @GetMapping("/teachers/export")
    public void exportToCSV(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=teachers.csv");

        List<Teacher> teachers = teacherService.getAllTeachers();
        PrintWriter writer = response.getWriter();

        // Header row
        writer.println("ID,FirstName,LastName,Email");

        // Data rows
        for (Teacher t : teachers) {
            writer.println(t.getId() + "," + t.getFirstName() + "," + t.getLastName() + "," + t.getEmail());
        }

        writer.flush();
        writer.close();
    }
}
