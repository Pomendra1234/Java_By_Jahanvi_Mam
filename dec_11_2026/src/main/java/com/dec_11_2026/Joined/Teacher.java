package com.dec_11_2026.Joined;

import jakarta.persistence.*;

@Entity
@Table(name = "teacher")
@PrimaryKeyJoinColumn(name = "id")
public class Teacher extends Person {

    private double salary;

    public Teacher() {
    }

    public Teacher(String name, String email, double salary) {
        super(name, email);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}