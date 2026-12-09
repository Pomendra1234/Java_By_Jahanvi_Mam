package com.hibernateproject2;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/*
Assignment 1 – Entity Mapping

Create an Employee entity with:
- id
- name
- email
- salary
- department
 */
@Entity 
@Table (name="Employee")
public class Employee {
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private double salary;
    @ManyToOne   //@ManyToOne(cascade=cascadeType.All/persist)
    @JoinColumn (name="department_id")
    private Department department;

    public Employee() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    
}
