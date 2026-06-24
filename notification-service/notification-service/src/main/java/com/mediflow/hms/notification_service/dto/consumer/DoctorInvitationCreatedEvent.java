package com.mediflow.hms.notification_service.dto.consumer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorInvitationCreatedEvent {
    private UUID doctorId;
    private String email;
    private String token;
}
