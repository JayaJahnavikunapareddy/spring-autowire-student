package com.klef.fsad.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;

    @Autowired
    private Certification certification;

    public Student() {
        id = 1;
        name = "Jahnavi";
        gender = "Female";
    }

    public void display() {
        System.out.println("Student ID : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Gender : " + gender);

        System.out.println("Certification ID : " + certification.getId());
        System.out.println("Certification Name : " + certification.getName());
        System.out.println("Completion Date : " + certification.getDateOfCompletion());
    }
}