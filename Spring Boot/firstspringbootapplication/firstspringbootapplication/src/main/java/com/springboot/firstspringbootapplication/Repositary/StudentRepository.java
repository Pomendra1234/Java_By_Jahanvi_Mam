package com.springboot.firstspringbootapplication.Repositary;


import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.firstspringbootapplication.Entity.Student;


public interface StudentRepository extends JpaRepository<Student, Long> {

}