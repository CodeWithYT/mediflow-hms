package com.mediflow.hms.doctor_service.security;

import com.mediflow.hms.doctor_service.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CurrentUser {
    private UUID userId;
    private List<Role> roles;
}
