package com.dec_11_2026.Table_For_Each;



import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")

public class Student extends Person {
    

    private String course;

    public Student() {
    }

    public Student(String name, String email, String course) {
        super(name, email);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student [course=" + course + ", getId()=" + getId() + ", getName()=" + getName() + ", getEmail()="
                + getEmail() + "]";
    }

    
}
