package com.mediflow.hms.auth_service.security.jwtservice;

import com.mediflow.hms.auth_service.auth.dto.RefreshTokenRequest;
import com.mediflow.hms.auth_service.auth.dto.RefreshTokenResponse;
import com.mediflow.hms.auth_service.auth.entity.Role;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface JwtService {
    public String token (UUID userId, List<Role> roles);
    public String refreshToken (UUID userId);
    public Claims getClaimsFromToken(String token);
    public UUID getUserIdFromToken (String token);
    public boolean isTokenValid (String token);
    public List<GrantedAuthority> extractAuthorities(String token);
    public RefreshTokenResponse refreshAccessToken(RefreshTokenRequest refreshToken);
}
