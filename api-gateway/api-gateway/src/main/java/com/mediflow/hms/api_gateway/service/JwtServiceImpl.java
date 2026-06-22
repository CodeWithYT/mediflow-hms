package com.mediflow.hms.api_gateway.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class JwtServiceImpl implements JwtService {
    @Value("${jwt.secret}")
    private String secretKey;
    @Value("${jwt.refresh.expiration}")
    private Long refreshExpiration;
    @Value("${jwt.token.expiration}")
    private Long tokenExpiration;
    @Value("${jwt.issuer}")
    private String issuer;

    private static SecretKey getSigningKey(String secretKey){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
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

}
