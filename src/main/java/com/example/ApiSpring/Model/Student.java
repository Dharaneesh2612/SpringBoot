package com.example.ApiSpring.Model;

public class Student {

    private int rollno;
    private String name;
    private String department;

    public Student(int rno, String name, String department) {
        this.rollno = rno;
        this.name = name;
        this.department = department;

    }

    public int getId() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getRno() {
        return rollno;
    }
}