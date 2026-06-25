package com.mediflow.hms.notification_service.service;

import com.mediflow.hms.event.contract.DoctorInvitationCreatedEvent;

public interface EmailService {
    void sendDoctorInvitation (DoctorInvitationCreatedEvent event);
}
