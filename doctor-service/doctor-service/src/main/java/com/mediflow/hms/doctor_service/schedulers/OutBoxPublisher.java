package com.mediflow.hms.doctor_service.schedulers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mediflow.hms.doctor_service.dto.event_dto.DoctorInvitationCreatedEvent;
import com.mediflow.hms.doctor_service.entity.OutboxEvent;
import com.mediflow.hms.doctor_service.messaging.KafkaProducer;
import com.mediflow.hms.doctor_service.repository.OutboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutBoxPublisher {
    private final OutboxRepository outboxRepository;
    private final KafkaProducer kafkaProducer;
    private final ObjectMapper objectMapper;

    @Scheduled(fixedDelay = 5000)
    public void publish(){
       List<OutboxEvent> events = outboxRepository.findTop100ByPublishedFalseOrderByCreatedAtAsc();
       events.forEach(event -> {
           try {
               System.out.println("outbox scheduler running...................");
               System.out.println("payload: "+ event.getPayload());
               DoctorInvitationCreatedEvent invitationCreatedEvent = objectMapper.readValue(event.getPayload(), DoctorInvitationCreatedEvent.class);
               kafkaProducer.send("doctor-created-events", invitationCreatedEvent);
               event.setPublished(true);
               outboxRepository.save(event);
           }catch (Exception e){
                log.error("Event publishing failed {}", event.getId());
           }
       });
    }
}
