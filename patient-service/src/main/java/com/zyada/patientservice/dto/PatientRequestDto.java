package com.zyada.patientservice.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PatientRequestDto {
    @NotNull(message = "Name is Required")
    private String name;

    @NotNull(message = "Email is Required")
    @Email(message = "Email Should Be Valid")
    private String email;

    @NotNull(message = "Phone is Required")
    private String phone;

    @NotNull(message = "Address is Required")
    private String address;

    @NotNull(message = "BirthDate is Required")
    private LocalDate birthDate;
}
