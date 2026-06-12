package com.example.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("student", new Student());
        return "addstudent";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student, Model model) {

        if (student.getMarks() > 100) {
            model.addAttribute("error", "Marks cannot be greater than 100");
            model.addAttribute("student", student);
            return "addstudent";
        }

        String result = service.saveStudent(student);

        if (result.equals("DUPLICATE")) {
            model.addAttribute("error", "Student already exists!");
            model.addAttribute("student", student);
            return "addstudent";
        }

        return "redirect:/view";
    }

    @GetMapping("/view")
    public String viewStudents(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "viewstudents";
    }

    // ✅ FIXED EDIT (IMPORTANT)
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable int id, Model model) {

        Student student = service.getStudentById(id);

        // 🔥 prevent 500 error
        if (student == null) {
            return "redirect:/view";
        }

        model.addAttribute("student", student);

        // 🔥 IMPORTANT: matches your file name
        return "editstudent";
    }

    // ✅ UPDATE METHOD (MUST HAVE)
    @PostMapping("/update")
    public String updateStudent(@ModelAttribute Student student, Model model) {

        if (student.getMarks() > 100) {
            model.addAttribute("error", "Marks cannot be greater than 100");
            model.addAttribute("student", student);
            return "editstudent";
        }

        service.saveStudent(student);
        return "redirect:/view";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
        return "redirect:/view";
    }
}