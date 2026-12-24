package com.spring.studentreport.service;




import com.spring.studentreport.entity.Student;
import com.spring.studentreport.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return repository.getAllStudents();
    }

    // Get Student By ID
    public Optional<Student> getStudentById(int id) {
        return repository.getStudentById(id);
    }

    // Add Student
    public void addStudent(Student student) {
        repository.addStudent(student);
    }

    // Update Student
    public void updateStudent(int id, Student student) {
        repository.updateStudent(id, student);
    }

    // Delete Student
    public void deleteStudent(int id) {
        repository.deleteStudent(id);
    }
}

