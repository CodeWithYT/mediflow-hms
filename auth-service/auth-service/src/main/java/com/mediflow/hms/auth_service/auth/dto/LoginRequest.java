package com.mediflow.hms.auth_service.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    @NotBlank(message = "email required")
    @Email(message = "invalid email")
    private String email;
    @NotBlank(message = "password required")
    private String password;
}
