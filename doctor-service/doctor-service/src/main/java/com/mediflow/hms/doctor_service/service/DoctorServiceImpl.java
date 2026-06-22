package com.mediflow.hms.doctor_service.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mediflow.hms.doctor_service.dto.DoctorRequest;
import com.mediflow.hms.doctor_service.dto.DoctorResponse;
import com.mediflow.hms.doctor_service.dto.UpdateDoctorRequest;
import com.mediflow.hms.doctor_service.dto.event_dto.DoctorInvitationCreatedEvent;
import com.mediflow.hms.doctor_service.entity.Doctor;
import com.mediflow.hms.doctor_service.entity.DoctorInvitation;
import com.mediflow.hms.doctor_service.entity.OutboxEvent;
import com.mediflow.hms.doctor_service.enums.DoctorStatus;
import com.mediflow.hms.doctor_service.exceptions.DoctorAlreadyExistsException;
import com.mediflow.hms.doctor_service.exceptions.NoDoctorFoundException;
import com.mediflow.hms.doctor_service.external.clients.AuthClient;
import com.mediflow.hms.doctor_service.repository.DoctorInvitationRepository;
import com.mediflow.hms.doctor_service.repository.DoctorRepository;
import com.mediflow.hms.doctor_service.repository.OutboxRepository;
import com.mediflow.hms.doctor_service.security.CurrentUserProvider;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final CurrentUserProvider currentUserProvider;
    private final AuthClient authClient;
    private final DoctorInvitationRepository doctorInvitationRepository;
    private final ObjectMapper objectMapper;
    private final OutboxRepository outboxRepository;

    @Override
    @Transactional
    public DoctorResponse createDoctor(DoctorRequest doctorRequest) {
        if (doctorRepository.existsByDoctorLicenseNumber(doctorRequest.getDoctorLicenseNumber())) {
            throw new DoctorAlreadyExistsException("Doctor profile already exists");
        }
        Doctor doctor = modelMapper.map(doctorRequest, Doctor.class);
        doctor.setStatus(DoctorStatus.INVITED);
        Doctor savedDoctor = doctorRepository.save(doctor);
//        create doctor invitation
        DoctorInvitation doctorInvitation = doctorInvitationObject(savedDoctor, doctorRequest.getEmail());
        doctorInvitationRepository.save(doctorInvitation);
//        create outbox event
        DoctorInvitationCreatedEvent event = new DoctorInvitationCreatedEvent(savedDoctor.getDoctorId(), doctorInvitation.getEmail(), doctorInvitation.getToken());
        try {
        OutboxEvent outbox = createOutBoxEvent("DOCTOR_INVITATION_CREATED", event);
        outboxRepository.save(outbox);
        }
        catch (JsonProcessingException e){
            throw new RuntimeException(e);
        }

        return modelMapper.map(savedDoctor, DoctorResponse.class);
    }

    private <T>OutboxEvent createOutBoxEvent(String eventType, T event) throws JsonProcessingException {
        OutboxEvent outboxEvent = new OutboxEvent();
        outboxEvent.setEventType(eventType);
        outboxEvent.setPayload(objectMapper.writeValueAsString(event));
        outboxEvent.setCreatedAt(LocalDateTime.now());
        outboxEvent.setPublished(false);
        return outboxEvent;
    }


    @Override
    public DoctorResponse getDoctorByAuthUserId() {
        Doctor doctor = getDoctorEntityByAuthUserId();
        return modelMapper.map(doctor, DoctorResponse.class);
    }

    @Override
    @Transactional
    public DoctorResponse updateDoctor(UpdateDoctorRequest updateDoctorRequest) {
        Doctor doctor = getDoctorEntityByAuthUserId();
        modelMapper.map(updateDoctorRequest, doctor);
        return modelMapper.map(doctor, DoctorResponse.class);
    }

    @Override
    @Transactional
    public void deleteDoctor() {
        Doctor doctor = getDoctorEntityByAuthUserId();
        doctor.setDeletedAt(LocalDateTime.now());
        doctor.setDeletedBy(getUserId());
        doctor.setStatus(DoctorStatus.DEACTIVATED);
//        make feign client call to auth service to disable the account
        authClient.disableAccount(doctor.getAuthUserId());
    }

    private UUID getUserId() {
        return currentUserProvider.getCurrentUser().getUserId();
    }

    private Doctor getDoctorEntityByAuthUserId() {
        UUID userId = getUserId();
        return doctorRepository.findByAuthUserIdAndDeletedAtIsNull(userId).orElseThrow(() -> new NoDoctorFoundException("no doctor found with id: " + userId));
    }

    private DoctorInvitation doctorInvitationObject(Doctor doctor, String email) {
        DoctorInvitation doctorInvitation = new DoctorInvitation();
        doctorInvitation.setDoctor(doctor);
        doctorInvitation.setEmail(email);
        doctorInvitation.setExpiresAt(LocalDateTime.now().plusHours(24));
        doctorInvitation.setUsed(false);
        doctorInvitation.setToken(UUID.randomUUID().toString());
        return doctorInvitation;
    }
}
