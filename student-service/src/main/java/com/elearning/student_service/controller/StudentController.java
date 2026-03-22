package com.elearning.student_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.elearning.student_service.entity.Student;
import com.elearning.student_service.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studservice;

    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {
        return studservice.registerStudent(student);
    }

    @PostMapping("/login")
    public Student loginStudent(@RequestBody Student loginRequest) {
        return studservice.login(loginRequest.getEmail(), loginRequest.getPassword());
    }

    @GetMapping
    public List<Student> getAllStudent() {
        return studservice.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studservice.getStudentByID(id);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studservice.deleteStudent(id);
    }
}
