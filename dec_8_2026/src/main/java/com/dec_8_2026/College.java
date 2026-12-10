package com.dec_8_2026;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="college")
public class College {
    
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private  int id;
    @Column(
        name="college_Name",
        length=50,
        nullable=false,
        unique=true
    )
    private String college_Name;
    @OneToMany(mappedBy="college",cascade=CascadeType.ALL,fetch=FetchType.LAZY)
    private List<Student> lists=new ArrayList<>();
    public College() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public String getCollege_Name() {
        return college_Name;
    }
    public void setCollege_Name(String college_Name) {
        this.college_Name = college_Name;
    }
    public List<Student> getLists() {
        return lists;
    }
    public void setStudent(Student student) {
        this.lists.add(student);
    }
    public void fetch(){
        System.out.println("Student Lists.");
        List<Student> list=this.getLists();
        for(Student s:list){
            System.out.println(s);
        }
    }
    @Override
    public String toString() {
        return "College [id=" + id + ", college_Name=" + college_Name + "]";
    }
    
}