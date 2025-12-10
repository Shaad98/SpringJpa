package com.example.rest.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.example.rest.dto.BloodGroupTypeResponseEntity;
import com.example.rest.model.BloodGroupType;
import com.example.rest.model.Patient;
import java.time.LocalDateTime;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // 1

    // If patient not found then it return null
    // If 1 found thent it return that
    // If list of patient found then it return first
    // It will not throw an error
    Patient findByName(String name);
    // Standard
    // Optional<Patient> findByName(String name);

    List<Patient> findByNameContainingOrderByDesc(String like);

    // 2

    // It will throw an error an run time bcz at run time it makes query
    // You are passing String required LocalDateTime

    // List<Patient> findByBirthDate(String birthDate);

    List<Patient> findByBirthDateOrEmail(LocalDateTime birthDate, String email);

    List<Patient> findByBirthDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroupType = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroupType") BloodGroupType bloodGroupType);

    @Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate ")
    List<Patient> findByAfterBornDate(@Param("birthDate") LocalDateTime date);

    @Query(value = "SELECT * FROM patients", nativeQuery = true)
    List<Patient> findAllPatients();
    // @Query("SELECT * FROM ")

    // 3
    // Mutation

    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name = :name WHERE p.id = :id")
    int updateNameById(@Param("name") String name, @Param("id") Long id);


    // 4
    // Projection
    // Only do with JPQL or by HQL not by Native queries


    // @Query("SELECT p.bloodGroupType , Count(p) FROM Patient p GROUP BY p.bloodGroupType")
    // List<Object[]> countEachBloodGroupType();

    @Query("SELECT new com.example.rest.model.BloodGroupType(p.bloodGroupType , Count(p)) FROM Patient p GROUP BY p.bloodGroupType")
    List<BloodGroupTypeResponseEntity> countEachBloodGroupType();

    
}
