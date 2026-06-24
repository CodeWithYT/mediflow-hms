package com.mediflow.hms.notification_service.consumer;

import com.mediflow.hms.notification_service.dto.consumer.DoctorInvitationCreatedEvent;
import com.mediflow.hms.notification_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class DoctorEventConsumer {
    private final EmailService emailService;
    @KafkaListener(
            topics = "doctor-created-events",
            groupId = "notification-service"
    )
    public void DoctorInvitationCreatedEvent (DoctorInvitationCreatedEvent event){
        log.info("Received doctor invitation created event {}", event);
        emailService.sendDoctorInvitation(event);
    }
}
