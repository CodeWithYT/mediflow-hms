package com.mediflow.hms.doctor_service.schedulers;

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

    @Scheduled(fixedDelay = 5000)
    public void publish(){
       List<OutboxEvent> events = outboxRepository.findTop100ByPublishedFalseOrderByCreatedAtAsc();
       events.forEach(event -> {
           try {
               System.out.println("outbox scheduler running...................");
               System.out.println("payload: "+ event.getPayload());
               kafkaProducer.send("doctor-created-events", event.getPayload());
               event.setPublished(true);
               outboxRepository.save(event);
           }catch (Exception e){
                log.error("Event publishing failed {}", event.getId());
           }
       });
    }
}
