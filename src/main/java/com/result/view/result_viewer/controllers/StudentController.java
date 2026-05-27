package com.result.view.result_viewer.controllers;

import com.result.view.result_viewer.entity.Student;
import com.result.view.result_viewer.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;

    // Add student api
    @PostMapping("/add")
    public Student addStudent( @RequestBody  Student student){
        return studentService.addStudent(student);
    }

    // get students api
    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }
}
