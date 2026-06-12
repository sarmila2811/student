package com.example.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    public String saveStudent(Student student) {

        boolean exists = repo.findAll()
                .stream()
                .anyMatch(s ->
                        s.getName().equalsIgnoreCase(student.getName())
                        && s.getId() != student.getId()
                );

        if (exists) {
            return "DUPLICATE";
        }

        repo.save(student);
        return "SUCCESS";
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }
}