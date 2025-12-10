package com.example.rest.model;

import java.time.LocalDateTime;



// import org.hibernate.annotations.CreationTimestamp;


// import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
// import jakarta.persistence.Index;
import jakarta.persistence.Table;
// import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "patients"
    // uniqueConstraints = {
    //     @UniqueConstraint(name="unique_patient_name_birth",columnNames = {"name","birthDate"})
    // }
    // indexes = @Index(name="idx_patient_birth_date",columnList = "birthDate , email")
)

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column(name = "patient_name",nullable = false,length = 40)
    private String name;

    // @Column(unique = true)
    private String email;

    // @CreationTimestamp
    // @Column(updatable = false)
    private LocalDateTime birthDate;

    private String gender;

    // IF YOU UPDATE (ORDINAL->STRING) IT CAN'T REFLECT IN DB SO DROP DB AND THEN START
    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroupType;

}
