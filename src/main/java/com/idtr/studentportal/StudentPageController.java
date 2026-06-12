package com.idtr.studentportal;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentPageController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ResultRepository resultRepository;

    @GetMapping("/student-page")
    public String studentPage(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("students",
                    studentRepository.findByNameContaining(keyword));
        } else {
            model.addAttribute("students",
                    studentRepository.findAll());
        }

        return "students";
    }

    @GetMapping("/add-student")
    public String addStudentPage() {
        return "add-student";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/edit-student/{id}")
    public String editStudentPage(
            @PathVariable Long id,
            Model model) {

        Student student =
                studentRepository.findById(id).orElse(null);

        model.addAttribute("student", student);

        return "edit-student";
    }

    @GetMapping("/student-profile/{id}")
    public String studentProfile(
            @PathVariable Long id,
            Model model) {

        Student student =
                studentRepository.findById(id).orElse(null);

        model.addAttribute("student", student);

        return "student-profile";
    }

    @GetMapping("/upload-result/{id}")
    public String uploadResultPage(
            @PathVariable Long id,
            Model model) {

        Student student =
                studentRepository.findById(id).orElse(null);

        model.addAttribute("student", student);

        return "upload-result";
    }

    @GetMapping("/marksheet/{id}")
    public String marksheetPage(
            @PathVariable Long id,
            Model model) {

        Student student =
                studentRepository.findById(id).orElse(null);

        List<Result> results =
                resultRepository.findByStudentId(id);

        model.addAttribute("student", student);
        model.addAttribute("results", results);

        return "marksheet";
    }

    @GetMapping("/admin")
    public String adminLoginPage() {
        return "admin-login";
    }
}