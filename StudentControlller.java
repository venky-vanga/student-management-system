package com.example.studentmanagement.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.studentmanagement.dto.StudentDTO;
import com.example.studentmanagement.service.StudentService;

import jakarta.validation.Valid;

@Controller
public class StudentControlller {
    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("studentDTO",
                new StudentDTO());

        model.addAttribute("students",
                service.getAllStudents());

        return "index";
    }

    @PostMapping("/save")
    public String saveStudent(
            @Valid @ModelAttribute StudentDTO studentDTO,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {

            model.addAttribute("students",
                    service.getAllStudents());

            return "index";
        }

        service.saveStudent(studentDTO);

        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(
            @PathVariable Long id) {

        service.deleteStudent(id);

        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String editStudent(
            @PathVariable Long id,
            Model model) {

        StudentDTO dto =
                service.getStudentById(id);

        model.addAttribute(
                "studentDTO",
                dto);

        model.addAttribute(
                "students",
                service.getAllStudents());

        return "index";
    }
}