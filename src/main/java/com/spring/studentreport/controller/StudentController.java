
package com.spring.studentreport.controller;

import com.spring.studentreport.entity.Student;
import com.spring.studentreport.service.StudentService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        return service.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Add student
    @PostMapping
    public ResponseEntity<Void> addStudent(@RequestBody Student student) {
        service.addStudent(student);
        return ResponseEntity.ok().build();
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        if (service.getStudentById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.updateStudent(id, student);
        return ResponseEntity.ok().build();
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id) {

        if (service.getStudentById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
