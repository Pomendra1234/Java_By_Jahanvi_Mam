package com.springboot.firstspringbootapplication.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.firstspringbootapplication.Entity.Student;
import com.springboot.firstspringbootapplication.Repositary.StudentRepository;
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepositary;

    public StudentController(StudentRepository sr){
        this.studentRepositary=sr;
    }

    // get students
    @GetMapping
    public List<Student> getAllStudents(){
        return studentRepositary.findAll();
    }

    @PostMapping
    public Student addStudent(@RequestBody Student s){
        return studentRepositary.save(s);
    }
}
