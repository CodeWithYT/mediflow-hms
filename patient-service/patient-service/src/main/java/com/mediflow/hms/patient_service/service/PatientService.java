package com.mediflow.hms.patient_service.service;

import com.mediflow.hms.patient_service.dto.PatientRequest;
import com.mediflow.hms.patient_service.dto.PatientResponse;
import com.mediflow.hms.patient_service.dto.UpdatePatientRequest;

import java.util.UUID;

public interface PatientService {
    PatientResponse createPatient (UUID authUserId, PatientRequest patientRequest);
    PatientResponse getPatientByAuthUserId(UUID authUserId);
    PatientResponse updatePatient(UUID userId, UpdatePatientRequest updatePatientRequest);
    void deletePatient(UUID userId);
}
