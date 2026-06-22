package com.mediflow.hms.doctor_service.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mediflow.hms.doctor_service.dto.DoctorRequest;
import com.mediflow.hms.doctor_service.dto.DoctorResponse;
import com.mediflow.hms.doctor_service.dto.UpdateDoctorRequest;

import java.util.UUID;

public interface DoctorService {
    DoctorResponse createDoctor (DoctorRequest doctorRequest);
    DoctorResponse getDoctorByAuthUserId();
    DoctorResponse updateDoctor(UpdateDoctorRequest updateDoctorRequest);
    void deleteDoctor();
}
