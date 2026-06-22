package com.mediflow.hms.doctor_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="outbox_events")
@Getter
@Setter
public class OutboxEvent {

    @Id
    @GeneratedValue
    private UUID id;

    private String eventType;

    @Column(columnDefinition = "TEXT")
    private String payload;


    private LocalDateTime createdAt;


    private boolean published;

}
