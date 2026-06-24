package com.mediflow.hms.notification_service.service.impl;

import com.mediflow.hms.notification_service.dto.consumer.DoctorInvitationCreatedEvent;
import com.mediflow.hms.notification_service.service.EmailService;
import com.mediflow.hms.notification_service.utils.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailServiceImpl implements EmailService {
    private static final String frontendUrl = Constants.frontendUrl;
    @Override
    public void sendDoctorInvitation(DoctorInvitationCreatedEvent event) {
        String link = frontendUrl+event.getToken();
        log.info("sending email to {} with link {}", event.getEmail(), link);
    }
}
