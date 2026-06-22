package com.mediflow.hms.patient_service.service.impl;

import com.mediflow.hms.patient_service.dto.PatientRequest;
import com.mediflow.hms.patient_service.dto.PatientResponse;
import com.mediflow.hms.patient_service.dto.UpdatePatientRequest;
import com.mediflow.hms.patient_service.entity.Patient;
import com.mediflow.hms.patient_service.repository.PatientRepository;
import com.mediflow.hms.patient_service.service.PatientService;
import com.mediflow.hms.patient_service.exceptions.PatientNotFoundException;
import com.mediflow.hms.patient_service.exceptions.PatientAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Override
    public PatientResponse createPatient(UUID authUserId, PatientRequest patientRequest) {
        if (patientRepository.existsByAuthUserId(authUserId)) {
            throw new PatientAlreadyExistsException("patient profile already exists for user: " + authUserId);
        }
        Patient patient = modelMapper.map(patientRequest, Patient.class);
        patient.setAuthUserId(authUserId);
        Patient savedPatient = patientRepository.save(patient);
        return modelMapper.map(savedPatient, PatientResponse.class);
    }

    @Override
    public PatientResponse getPatientByAuthUserId(UUID authUserId) {
        Patient patient = patientRepository.findByAuthUserIdAndDeletedAtIsNull(authUserId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found for user: " + authUserId));
        return modelMapper.map(patient, PatientResponse.class);
    }

    @Override
    @Transactional
    public PatientResponse updatePatient(UUID userId, UpdatePatientRequest updatePatientRequest) {
        Patient patient = patientRepository.findByAuthUserIdAndDeletedAtIsNull(userId).orElseThrow(()-> new PatientNotFoundException("Patient not found for user: " + userId));
        modelMapper.map(updatePatientRequest, patient);
        Patient updatedPatient = patientRepository.save(patient);
        return modelMapper.map(updatedPatient, PatientResponse.class);
    }

    @Override
    @Transactional
    public void deletePatient(UUID userId) {
        Patient patient = patientRepository.findByAuthUserIdAndDeletedAtIsNull(userId).orElseThrow(()->new PatientNotFoundException("Patient not found for user: " + userId));
        patient.setDeletedAt(LocalDateTime.now());
        patient.setDeletedBy(userId);
    }
}
