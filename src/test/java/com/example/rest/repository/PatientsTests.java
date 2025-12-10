package com.example.rest.repository;

import java.util.List;

import org.junit.jupiter.api.Assertions;
// import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.rest.model.Patient;

@SpringBootTest
public class PatientsTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    @Disabled
    public void testPatientRepository()
    {
        List<Patient> patient = patientRepository.findAll();
        System.out.println(patient);
    }

    @Test

  
    public void testPatientFindingByName()
    {
        Assertions.assertNotNull(patientRepository.findByName("Ravi"));
    }



}
