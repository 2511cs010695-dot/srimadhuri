package com.example.demo;
import java.util.List;
public interface StudentServiceInter {
 Student addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(int id);

    Student updateStudent(int id,Student student);

    String deleteStudent(int id);
}
