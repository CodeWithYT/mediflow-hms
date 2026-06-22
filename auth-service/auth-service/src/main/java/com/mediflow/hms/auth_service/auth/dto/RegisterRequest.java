package com.mediflow.hms.auth_service.auth.dto;

import com.mediflow.hms.auth_service.auth.entity.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RegisterRequest {
    @NotBlank(message = "email required")
    @Email(message = "invalid email")
    private String email;

    @Size(min = 3, message = "password must be minimum 3 characters long")
    private String password;

}
