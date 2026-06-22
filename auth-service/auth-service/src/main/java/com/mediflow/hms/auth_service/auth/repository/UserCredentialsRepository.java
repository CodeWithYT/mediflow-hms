package com.mediflow.hms.auth_service.auth.repository;

import com.mediflow.hms.auth_service.auth.entity.UserCredentials;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserCredentialsRepository extends JpaRepository<UserCredentials, UUID> {
    Optional<UserCredentials> findByEmail(String email);
    boolean existsByEmail(String email);
}
