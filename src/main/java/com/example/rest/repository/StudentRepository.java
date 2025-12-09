package com.example.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rest.model.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{

}
