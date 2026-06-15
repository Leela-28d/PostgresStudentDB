package com.example.postgresStudentDB;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class StudentService {
//    private List<Students> student_details=new ArrayList<>();
//    private List<Courses> course_details=new ArrayList<>();


    private final StudentRepository sp;
    private final CoursesRepository cp;

    public StudentService(StudentRepository sp, CoursesRepository cp){
        this.sp=sp;
        this.cp=cp;
    }

    public List<Students> getStudent(){
        return sp.findAll();
    }

    public List<Courses> getCourses(){
        return cp.findAll();
    }

    public Students addStudent(Students stud){
        sp.save(stud);
        return stud;
    }

    public Courses addCourse(Courses co){
        cp.save(co);
        return co;
    }


}
