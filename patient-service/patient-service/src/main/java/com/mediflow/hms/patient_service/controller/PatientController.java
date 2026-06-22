package com.mediflow.hms.patient_service.controller;

import com.mediflow.hms.patient_service.dto.PatientRequest;
import com.mediflow.hms.patient_service.dto.PatientResponse;
import com.mediflow.hms.patient_service.dto.UpdatePatientRequest;
import com.mediflow.hms.patient_service.response.ApiResponse;
import com.mediflow.hms.patient_service.security.CurrentUserProvider;
import com.mediflow.hms.patient_service.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;
    private final CurrentUserProvider currentUserProvider;

    @PostMapping("/profile")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<PatientResponse> createPatient(@Valid @RequestBody PatientRequest patientRequest){
        return new ApiResponse<>(patientService.createPatient(currentUserProvider.getCurrentUser().getUserId(), patientRequest));
    }

    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    public ApiResponse<PatientResponse> getMyProfile(){
        return new ApiResponse<>(patientService.getPatientByAuthUserId(currentUserProvider.getCurrentUser().getUserId()));
    }

    @PutMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    public ApiResponse<PatientResponse> updateProfile(@Valid @RequestBody UpdatePatientRequest updatePatientRequest){
        return new ApiResponse<>(patientService.updatePatient(currentUserProvider.getCurrentUser().getUserId(), updatePatientRequest));
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProfile (){
        patientService.deletePatient(currentUserProvider.getCurrentUser().getUserId());
    }
}
