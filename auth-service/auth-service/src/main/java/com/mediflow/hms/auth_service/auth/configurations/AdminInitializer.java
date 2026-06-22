package com.mediflow.hms.auth_service.auth.configurations;

import com.mediflow.hms.auth_service.auth.entity.AccountStatus;
import com.mediflow.hms.auth_service.auth.entity.Role;
import com.mediflow.hms.auth_service.auth.entity.UserCredentials;
import com.mediflow.hms.auth_service.auth.exceptions.UserAlreadyExistsException;
import com.mediflow.hms.auth_service.auth.repository.UserCredentialsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class AdminInitializer {
    private final UserCredentialsRepository userCredentialsRepository;
    @Bean
    public CommandLineRunner initializeAdmin (PasswordEncoder passwordEncoder){
        return args -> {
            if (userCredentialsRepository.existsByEmail("admin@gmail.com")){
                throw new UserAlreadyExistsException("Admin already exists");
            }
            UserCredentials admin = new UserCredentials();
            admin.setEmail("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("Admin@123"));
            admin.setRoles(List.of(Role.ADMIN));
            admin.setStatus(AccountStatus.ACTIVE);
            userCredentialsRepository.save(admin);
        };
    }
}
