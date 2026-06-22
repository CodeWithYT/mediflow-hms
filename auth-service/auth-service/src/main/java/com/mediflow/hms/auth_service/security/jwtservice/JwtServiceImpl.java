package com.mediflow.hms.auth_service.security.jwtservice;

import com.mediflow.hms.auth_service.auth.dto.RefreshTokenRequest;
import com.mediflow.hms.auth_service.auth.dto.RefreshTokenResponse;
import com.mediflow.hms.auth_service.auth.entity.Role;
import com.mediflow.hms.auth_service.auth.entity.UserCredentials;
import com.mediflow.hms.auth_service.auth.repository.UserCredentialsRepository;
import com.mediflow.hms.auth_service.security.exceptions.InvalidJwtException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JwtServiceImpl implements JwtService {
    @Value("${jwt.secret}")
    private String secretKey;
    @Value("${jwt.refresh.expiration}")
    private Long refreshExpiration;
    @Value("${jwt.token.expiration}")
    private Long tokenExpiration;
    @Value("${jwt.issuer}")
    private String issuer;
    private final UserCredentialsRepository userCredentialsRepository;

    private static SecretKey getSigningKey(String secretKey){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
    public String token (UUID userId, List<Role> roles) {
        return Jwts.builder()
                .subject(userId.toString())
                .claim("roles", roles)
                .issuer(issuer)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + tokenExpiration))
                .signWith(getSigningKey(secretKey)).compact();
    }

    @Override
    public String refreshToken(UUID userId) {
        return Jwts.builder()
                .subject(userId.toString())
                .issuer(issuer)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+ refreshExpiration))
                .signWith(getSigningKey(secretKey))
                .compact();
    }

    @Override
    public RefreshTokenResponse refreshAccessToken(RefreshTokenRequest refreshToken) {
        if (!isTokenValid(refreshToken.getRefreshToken())){
            throw new InvalidJwtException("invalid refresh token");
        }
        UserCredentials userCredentials = userCredentialsRepository.findById(getUserIdFromToken(refreshToken.getRefreshToken())).get();
        String newAccessToken = token(userCredentials.getId(), userCredentials.getRoles());
        return new RefreshTokenResponse(newAccessToken);
    }

    public Claims getClaimsFromToken(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey(secretKey))
                .build()
                .parseSignedClaims(token).getPayload();
    }
    public UUID getUserIdFromToken (String token) {
        return UUID.fromString(getClaimsFromToken(token).getSubject());
    }
    public boolean isTokenValid (String token){
        try {
            getClaimsFromToken(token);
            return true;
        }catch (JwtException | IllegalArgumentException ex){
            ex.printStackTrace();
            return false;
        }
    }

    public List<GrantedAuthority> extractAuthorities(String token) {
        Claims claims = getClaimsFromToken(token);
        List<String> roles = claims.get("roles", List.class);
        return roles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}
