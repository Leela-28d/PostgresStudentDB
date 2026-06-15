package com.example.postgresStudentDB;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/courseDetails")
public class CourseController {
    private final StudentService service;

    public CourseController(StudentService service){
        this.service=service;
    }

//    StudentService service=new StudentService();

    @GetMapping
    public List<Courses> viewCourse(){
        return service.getCourses();
    }


    @PostMapping
    public Courses addNew(Courses c){
        return service.addCourse(c);
    }
}
