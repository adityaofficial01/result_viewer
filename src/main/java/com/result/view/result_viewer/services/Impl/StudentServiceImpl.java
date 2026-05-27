package com.result.view.result_viewer.services.Impl;

import com.result.view.result_viewer.entity.Student;
import com.result.view.result_viewer.repository.StudentRepository;
import com.result.view.result_viewer.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentRepository studentRepository;

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
