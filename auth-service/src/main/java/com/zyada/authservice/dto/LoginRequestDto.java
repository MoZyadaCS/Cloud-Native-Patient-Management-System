package com.zyada.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDto {
    @NotBlank(message = "Email is Required")
    @Email(message = "Email Should Be Valid")
    private String email;
    @NotBlank(message = "Password is Required")
    @Size(min = 8, message = "Password should be at least 8 characters long")
    private String password;
}
