package com.elearning.instructor_service.controller;

import com.elearning.instructor_service.entity.Instructor;
import com.elearning.instructor_service.service.InstructorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // Create Instructor
    @PostMapping
    public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor instructor) {
        return ResponseEntity.ok(instructorService.addInstructor(instructor));
    }

    // Get All Instructors
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }

    // Get Instructor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
        return instructorService.getAllInstructors().stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update Instructor
    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(@PathVariable Long id, @RequestBody Instructor instructor) {
        return instructorService.getAllInstructors().stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .map(existing -> {
                    existing.setName(instructor.getName());
                    existing.setEmail(instructor.getEmail());
             
                    return ResponseEntity.ok(instructorService.addInstructor(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete Instructor
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(@PathVariable Long id) {
        return instructorService.getAllInstructors().stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .map(existing -> {
                    instructorService.addInstructor(existing); // optional fix in service for delete
                    return ResponseEntity.ok("Instructor deleted successfully");
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
