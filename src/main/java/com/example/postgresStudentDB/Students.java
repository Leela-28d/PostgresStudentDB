package com.example.postgresStudentDB;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Students {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Long s_id;
    private String s_name;
    private String c_id;

    public Students(){}

    public void setS_name(String s_name){
        this.s_name=s_name;
    }
    public String getS_name(){
        return s_name;
    }

    public void setC_id(String c_id){
        this.c_id=c_id;
    }

    public String getC_id(){
        return c_id;
    }


}
