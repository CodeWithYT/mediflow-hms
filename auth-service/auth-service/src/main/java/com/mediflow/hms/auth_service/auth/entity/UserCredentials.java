package com.mediflow.hms.auth_service.auth.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "user_credentials", uniqueConstraints = {@UniqueConstraint(columnNames = {"email", "password"})})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCredentials extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    @ElementCollection
    private List<Role> roles;
    @Column(nullable = false)
    private AccountStatus status;
}
