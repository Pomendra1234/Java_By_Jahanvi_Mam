package com.dec_11_2026.Joined;



import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
@PrimaryKeyJoinColumn(name = "id")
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
