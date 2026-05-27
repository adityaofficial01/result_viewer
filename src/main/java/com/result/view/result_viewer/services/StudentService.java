package com.result.view.result_viewer.services;

import com.result.view.result_viewer.entity.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(Student student);

    List<Student> getAllStudents();
}
