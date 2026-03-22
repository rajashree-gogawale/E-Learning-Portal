package com.elearning.student_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.student_service.entity.Student;
import com.elearning.student_service.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentrepo;

    // Register a new student
    public Student registerStudent(Student student) {
        if (studentrepo.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        return studentrepo.save(student);
    }

    // Login a student
    public Student login(String email, String password) {
        return studentrepo.findByEmailAndPassword(email, password)
                .orElseThrow(() -> new RuntimeException("Invalid Credentials"));
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentrepo.findAll();
    }

    // Get a student by ID
    public Student getStudentByID(Long id) {
        return studentrepo.findById(id).orElse(null);
    }

    // Delete a student by ID
    public void deleteStudent(Long id) {
        studentrepo.deleteById(id);
    }
}
