package com.mediflow.hms.auth_service.auth.service.impl;

import com.mediflow.hms.auth_service.auth.dto.LoginRequest;
import com.mediflow.hms.auth_service.auth.dto.LoginResponse;
import com.mediflow.hms.auth_service.auth.dto.RegisterRequest;
import com.mediflow.hms.auth_service.auth.dto.RegisterResponse;
import com.mediflow.hms.auth_service.auth.entity.AccountStatus;
import com.mediflow.hms.auth_service.auth.entity.Role;
import com.mediflow.hms.auth_service.auth.entity.User;
import com.mediflow.hms.auth_service.auth.entity.UserCredentials;
import com.mediflow.hms.auth_service.auth.exceptions.AccountStateException;
import com.mediflow.hms.auth_service.auth.exceptions.UserAlreadyExistsException;
import com.mediflow.hms.auth_service.auth.repository.UserCredentialsRepository;
import com.mediflow.hms.auth_service.auth.service.AuthService;
import com.mediflow.hms.auth_service.security.jwtservice.JwtService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserCredentialsRepository userCredentialsRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    @Override
    public RegisterResponse register(RegisterRequest request) {
        if(validateEmail(request.getEmail())){
            throw new UserAlreadyExistsException("user already exists with email: "+ request.getEmail());
        }
        UserCredentials userCredentials = modelMapper.map(request, UserCredentials.class);

        userCredentials.setPassword(passwordEncoder.encode(request.getPassword()));
        userCredentials.setRoles(List.of(Role.PATIENT));
        userCredentials.setStatus(AccountStatus.ACTIVE);

        UserCredentials savedUserCredentials = userCredentialsRepository.save(userCredentials);

        String token = jwtService.token(savedUserCredentials.getId(), savedUserCredentials.getRoles());
        String refreshToken = jwtService.refreshToken(savedUserCredentials.getId());

        RegisterResponse registerResponse = modelMapper.map(savedUserCredentials, RegisterResponse.class);
        registerResponse.setToken(token);
        registerResponse.setRefreshToken(refreshToken);

        return registerResponse;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        User user = (User) authentication.getPrincipal();
        if (user.getAccountStatus() != AccountStatus.ACTIVE){
            throw new AccountStateException(user.getAccountStatus());
        }
        String token = jwtService.token(user.getUserId(), user.getRoles());
        String refreshToken = jwtService.refreshToken(user.getUserId());

        LoginResponse loginResponse = modelMapper.map(user.getUserCredentials(), LoginResponse.class);
        loginResponse.setToken(token);
        loginResponse.setRefreshToken(refreshToken);

        return loginResponse;
    }

    @Override
    @Transactional
    public void disableAccount(UUID authUserId) {
        UserCredentials userCredentials = userCredentialsRepository.findById(authUserId).orElseThrow(()-> new UsernameNotFoundException("no user found with id: "+ authUserId));
        userCredentials.setStatus(AccountStatus.DELETED);
    }

    private boolean validateEmail(String email) {
        return userCredentialsRepository.existsByEmail(email);
    }
}
