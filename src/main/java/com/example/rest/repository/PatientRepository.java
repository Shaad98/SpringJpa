package com.example.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rest.model.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{

}
