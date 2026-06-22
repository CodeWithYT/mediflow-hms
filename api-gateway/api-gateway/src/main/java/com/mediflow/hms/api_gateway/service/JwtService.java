package com.mediflow.hms.api_gateway.service;

import io.jsonwebtoken.Claims;

public interface JwtService {
    public Claims getClaimsFromToken(String token);
    public boolean isTokenValid (String token);
}
