package com.mediflow.hms.patient_service.security;

import com.mediflow.hms.patient_service.security.enums.Role;
import com.mediflow.hms.patient_service.utils.Constants;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CurrentUserProviderImpl implements CurrentUserProvider{
    private final HttpServletRequest request;
    @Override
    public CurrentUser getCurrentUser() {
        String userId = request.getHeader(Constants.USER_ID_HEADER);
        String userRoles = request.getHeader(Constants.USER_ROLES_HEADER);
        if (userId == null || userId.isBlank()){
            throw new IllegalArgumentException("user id header not found");
        }
        List<Role> roles = parseRoles(userRoles);
        return new CurrentUser(UUID.fromString(userId), roles);
    }

    private List<Role> parseRoles(String userRoles) {
        return Arrays.stream(userRoles.replace("[", "").replace("]", "").split(",")).map(String::trim).map(Role::valueOf).collect(Collectors.toList());
    }
}
