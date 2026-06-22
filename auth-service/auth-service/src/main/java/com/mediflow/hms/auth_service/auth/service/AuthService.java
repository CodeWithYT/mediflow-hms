package com.mediflow.hms.auth_service.auth.service;

import com.mediflow.hms.auth_service.auth.dto.LoginRequest;
import com.mediflow.hms.auth_service.auth.dto.LoginResponse;
import com.mediflow.hms.auth_service.auth.dto.RegisterRequest;
import com.mediflow.hms.auth_service.auth.dto.RegisterResponse;

import java.util.UUID;

public interface AuthService {
    RegisterResponse register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
    void disableAccount (UUID authUserId);
}
