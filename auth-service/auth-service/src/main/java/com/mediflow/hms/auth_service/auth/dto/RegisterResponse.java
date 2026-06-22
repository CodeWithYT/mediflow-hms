package com.mediflow.hms.auth_service.auth.dto;

import com.mediflow.hms.auth_service.auth.entity.AccountStatus;
import com.mediflow.hms.auth_service.auth.entity.Role;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class RegisterResponse {
    private UUID id;
    private String email;
    private List<Role> roles;
    private AccountStatus status;
    private String token;
    private String refreshToken;
}
