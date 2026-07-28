package com.example.demo;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.*;

@Service
public class StudentService implements StudentServiceInter {

    @Autowired
    private StudentRepository repository;

    // Add Student
    @Override
    public Student addStudent(Student student) {

        return repository.save(student);
    }

    // Get All Students
    @Override
    public List<Student> getAllStudents() {

        return repository.findAll();
    }

    // Get Student By Id
    @Override
    public Student getStudentById(int id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Not Found"));
    }

    // Update Student
    @Override
    public Student updateStudent(int id, Student student) {

        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Not Found"));

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setAge(student.getAge());

        return repository.save(existingStudent);
    }

    // Delete Student
    @Override
    public String deleteStudent(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Not Found"));

        repository.delete(student);

        return "Student Deleted Successfully";
    }

}