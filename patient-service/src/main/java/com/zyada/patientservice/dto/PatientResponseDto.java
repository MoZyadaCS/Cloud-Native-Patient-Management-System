package com.zyada.patientservice.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class PatientResponseDto {
    private UUID id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDate birthDate;
}
