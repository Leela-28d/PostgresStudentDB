package com.example.postgresStudentDB;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/studentDetails")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }

    @GetMapping

    public List<Students> viewStudents(){
        return service.getStudent();
    }

    @PostMapping
    public Students addNew(@RequestBody Students s){
        return service.addStudent(s);
    }
}
