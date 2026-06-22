package com.mediflow.hms.auth_service.auth.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Getter
public class User implements UserDetails {
    private final UserCredentials userCredentials;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return userCredentials.getRoles().stream().
                map(
                        role ->new SimpleGrantedAuthority("ROLE_"+role.name()))
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return userCredentials.getPassword();
    }

    @Override
    public String getUsername() {
        return userCredentials.getEmail();
    }

    public UUID getUserId() {
        return userCredentials.getId();
    }

    public AccountStatus getAccountStatus(){
        return userCredentials.getStatus();
    }

    public List<Role> getRoles() {
        return userCredentials.getRoles();
    }
}
