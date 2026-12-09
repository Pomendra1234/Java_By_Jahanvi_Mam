package com.dec_8_2026;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="student")
public class Student {
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private int id;
    @Column(
        name="Name",
        length=50,
        nullable=false
    )
    private String name;
    @Column (
        name="email",
        unique=true
    )
    private String email;
    @Column(
        name="fees"
    )
    private double fees;

    @ManyToOne
    @JoinColumn(name="department_id",fetch=FetchType.EAGER)
    private Department department;
    public Student() {
        
    }
    public Student(String email, double fees, String name) {
        this.email = email;
        this.fees = fees;
        this.name = name;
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

    public double getFees() {
        return fees;
    }

    public void setFees(double fees) {
        this.fees = fees;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", email=").append(email);
        sb.append(", fees=").append(fees);
        sb.append('}');
        return sb.toString();
    }
    

}