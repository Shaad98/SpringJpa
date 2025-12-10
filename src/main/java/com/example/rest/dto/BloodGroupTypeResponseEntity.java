package com.example.rest.dto;

import com.example.rest.model.BloodGroupType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BloodGroupTypeResponseEntity {

    private BloodGroupType bloodGroupType;
    private Long count;
}
