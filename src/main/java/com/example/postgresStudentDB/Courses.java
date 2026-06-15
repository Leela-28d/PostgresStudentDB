package com.example.postgresStudentDB;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Courses {
    @Id

    private Long s_id;
    private String course_name;
    private String c_id;

    public Courses(){}

    public Courses(String c_id, String course_name){
        this.c_id=c_id;
        this.course_name=course_name;
    }

    public String getC_id(){
        return c_id;
    }

    public String getCourse_name(){
        return course_name;
    }
}
