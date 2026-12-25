package com.practiceofspringboot.practice.Repositary;


import org.springframework.data.jpa.repository.JpaRepository;

import com.practiceofspringboot.practice.Entity.StudentEntity;



public interface StudentRepository
        extends JpaRepository<StudentEntity, Long> {

}