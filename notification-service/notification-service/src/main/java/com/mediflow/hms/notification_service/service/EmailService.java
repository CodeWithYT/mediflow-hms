package com.mediflow.hms.notification_service.service;

import com.mediflow.hms.notification_service.dto.consumer.DoctorInvitationCreatedEvent;

public interface EmailService {
    void sendDoctorInvitation (DoctorInvitationCreatedEvent event);
}
