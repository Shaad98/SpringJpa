package com.example.rest.repository;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.rest.model.Patient;

@SpringBootTest
public class PatientsTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatientRepository()
    {
        List<Patient> patient = patientRepository.findAll();
        System.out.println(patient);
    }

}
