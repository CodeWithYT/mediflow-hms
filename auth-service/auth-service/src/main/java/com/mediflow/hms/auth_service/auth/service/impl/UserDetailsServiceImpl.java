package com.mediflow.hms.auth_service.auth.service.impl;

import com.mediflow.hms.auth_service.auth.entity.User;
import com.mediflow.hms.auth_service.auth.entity.UserCredentials;
import com.mediflow.hms.auth_service.auth.repository.UserCredentialsRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserCredentialsRepository userCredentialsRepository;
    private final ModelMapper mapper;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserCredentials userCredentials = userCredentialsRepository.findByEmail(username)
                .orElseThrow(()-> new UsernameNotFoundException("no user found with: " + username));
        return new User(userCredentials);
    }
}
