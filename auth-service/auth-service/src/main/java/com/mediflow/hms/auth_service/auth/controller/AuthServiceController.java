package com.mediflow.hms.auth_service.auth.controller;

import com.mediflow.hms.auth_service.auth.dto.*;
import com.mediflow.hms.auth_service.auth.service.AuthService;
import com.mediflow.hms.auth_service.security.jwtservice.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthServiceController {
    private final AuthService authService;
    private final JwtService jwtService;
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register (@Valid @RequestBody RegisterRequest request){
        return authService.register(request);
    }
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponse login (@Valid @RequestBody LoginRequest request){
        return authService.login(request);
    }
    @PostMapping("/refresh")
    @ResponseStatus(HttpStatus.OK)
    public RefreshTokenResponse refreshToken(@RequestBody RefreshTokenRequest request){
        System.out.println("inside auth controller");
        return jwtService.refreshAccessToken(request);
    }
    @PatchMapping("/{id}/disable")
    @ResponseStatus(HttpStatus.OK)
    public void disableAccount(@PathVariable UUID id){
        authService.disableAccount(id);
    }
}
