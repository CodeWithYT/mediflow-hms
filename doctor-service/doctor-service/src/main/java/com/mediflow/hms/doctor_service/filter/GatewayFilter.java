package com.mediflow.hms.doctor_service.filter;

import com.mediflow.hms.doctor_service.utils.Constants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
public class GatewayFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String userId = request.getHeader(Constants.USER_ID_HEADER);
        String roles = request.getHeader(Constants.USER_ROLES_HEADER);

        if (userId !=null && roles != null){
            List<SimpleGrantedAuthority> authorities = Arrays.stream(roles
                    .replace("[", "")
                    .replace("]", "")
                    .split(",")
            )
                    .map(String::trim)
                    .map(role -> new SimpleGrantedAuthority("ROLE_"+role))
                    .toList();
            Authentication authentication = new UsernamePasswordAuthenticationToken(userId, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        filterChain.doFilter(request, response);
    }
}
