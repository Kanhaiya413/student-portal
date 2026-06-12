package com.idtr.studentportal;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private StudentRepository studentRepository;

    @ResponseBody
    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    @ResponseBody
    @GetMapping("/add")
    public String addStudent() {

        Student s = new Student();

        s.setName("Kanhaiya");
        s.setRollNo("IDTR001");
        s.setCourse("Java Full Stack");
        s.setEmail("kanhaiya@gmail.com");
        s.setMobile("9876543210");
        s.setPassword("123456");

        s.setDob("01-01-2000");
        s.setBloodGroup("O+");
        s.setGuardianName("Father Name");
        s.setAddress("Jamshedpur");
        s.setQualification("12th");

        studentRepository.save(s);

        return "Student Saved!";
    }

    @ResponseBody
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentRepository.deleteById(id);

        return "Student Deleted!";
    }

    @PostMapping("/save-student")
    public String saveStudent(
            @RequestParam String name,
            @RequestParam String rollNo,
            @RequestParam String course,
            @RequestParam String email,
            @RequestParam String mobile,
            @RequestParam String password,
            @RequestParam String dob,
            @RequestParam String bloodGroup,
            @RequestParam String guardianName,
            @RequestParam String address,
            @RequestParam String qualification) {

        Student s = new Student();

        s.setName(name);
        s.setRollNo(rollNo);
        s.setCourse(course);
        s.setEmail(email);
        s.setMobile(mobile);
        s.setPassword(password);

        s.setDob(dob);
        s.setBloodGroup(bloodGroup);
        s.setGuardianName(guardianName);
        s.setAddress(address);
        s.setQualification(qualification);

        studentRepository.save(s);

        return "redirect:/student-page";
    }

    @PostMapping("/update/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String rollNo,
            @RequestParam String course,
            @RequestParam String email,
            @RequestParam String mobile,
            @RequestParam String password,
            @RequestParam String dob,
            @RequestParam String bloodGroup,
            @RequestParam String guardianName,
            @RequestParam String address,
            @RequestParam String qualification) {

        Student s = studentRepository.findById(id).orElse(null);

        if (s != null) {

            s.setName(name);
            s.setRollNo(rollNo);
            s.setCourse(course);
            s.setEmail(email);
            s.setMobile(mobile);
            s.setPassword(password);

            s.setDob(dob);
            s.setBloodGroup(bloodGroup);
            s.setGuardianName(guardianName);
            s.setAddress(address);
            s.setQualification(qualification);

            studentRepository.save(s);
        }

        return "redirect:/student-page";
    }

    @PostMapping("/student-login")
    public String studentLogin(
            @RequestParam String email,
            @RequestParam String password) {

        Student student =
                studentRepository.findByEmailAndPassword(
                        email,
                        password);

        if (student != null) {
            return "redirect:/student-profile/" + student.getId();
        }

        return "redirect:/login?error=true";
    }

    @PostMapping("/admin-login")
    public String adminLogin(
            @RequestParam String username,
            @RequestParam String password) {

        if (username.equals("admin")
                && password.equals("admin123")) {

            return "redirect:/student-page";
        }

        return "redirect:/login?error=true";
    }

    @PostMapping("/save-result")
    public String saveResult(
            @RequestParam Long studentId,
            @RequestParam String semester,
            @RequestParam Double cgpa,
            @RequestParam("subjectName") String[] subjectNames,
            @RequestParam("marks") Integer[] marks) {

        for (int i = 0; i < subjectNames.length; i++) {

            Result result = new Result();

            result.setStudentId(studentId);
            result.setSemester(semester);
            result.setCgpa(cgpa);
            result.setSubjectName(subjectNames[i]);
            result.setMarks(marks[i]);

            resultRepository.save(result);
        }

        return "redirect:/student-page";
    }
}