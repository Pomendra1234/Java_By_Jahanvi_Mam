package com.dec_11_2026.Table_For_Each;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "teacher")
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

    @Override
    public String toString() {
        return "Teacher [salary=" + salary + ", getId()=" + getId() + ", getName()=" + getName() + ", getEmail()="
                + getEmail() + "]";
    }

    
}