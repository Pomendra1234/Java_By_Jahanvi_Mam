package com.dec_16_2026;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "teacher")
public class Teacher  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String subject;
    private int experience;

    public Teacher() {}
    public Teacher(String name, String subject, int experience) {
        this.name = name; this.subject = subject; this.experience = experience;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSubject() { return subject; }
    public int getExperience() { return experience; }

    @Override
    public String toString() {
        return "Teacher{id=" + id + ", name=" + name + ", subject=" + subject + ", experience=" + experience + " yrs}";
    }
}
