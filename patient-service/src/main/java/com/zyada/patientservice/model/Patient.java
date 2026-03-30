package com.zyada.patientservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @NotNull
    private String name;
    @NotNull
    @Column(unique = true)
    @Email
    private String email;
    @NotNull
    private String phone;
    @NotNull
    private String address;
    @NotNull
    private LocalDate birthDate;
    @NotNull
    private LocalDate registrationDate = LocalDate.now();
}
