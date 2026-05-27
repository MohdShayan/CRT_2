package com.example.demo.service;

import com.example.demo.entity.Student;
import java.util.List;

public interface StudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    void deleteStudent(Long id);

    List<Student> getByBranch(String branch); // BONUS
}
