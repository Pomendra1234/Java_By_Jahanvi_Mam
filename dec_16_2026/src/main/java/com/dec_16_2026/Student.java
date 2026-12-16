package com.dec_16_2026;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "student")
public class Student  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String course;
    private int age;

    public Student() {}
    public Student(String name, String course, int age) {
        this.name = name; this.course = course; this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name=" + name + ", course=" + course + ", age=" + age + "}";
    }
}
