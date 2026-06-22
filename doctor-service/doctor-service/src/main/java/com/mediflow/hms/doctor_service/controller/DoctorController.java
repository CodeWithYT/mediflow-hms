package com.mediflow.hms.doctor_service.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mediflow.hms.doctor_service.dto.DoctorRequest;
import com.mediflow.hms.doctor_service.dto.DoctorResponse;
import com.mediflow.hms.doctor_service.dto.UpdateDoctorRequest;
import com.mediflow.hms.doctor_service.response.ApiResponse;
import com.mediflow.hms.doctor_service.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<DoctorResponse> createDoctor (@Valid @RequestBody DoctorRequest doctorRequest) throws JsonProcessingException {
        return new ApiResponse<>(doctorService.createDoctor(doctorRequest));
    }
    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    public ApiResponse<DoctorResponse> getMyProfile (){
        return new ApiResponse<>(doctorService.getDoctorByAuthUserId());
    }
    @PutMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    public ApiResponse<DoctorResponse> updateDoctor (@Valid @RequestBody UpdateDoctorRequest updateDoctorRequest){
        return new ApiResponse<>(doctorService.updateDoctor(updateDoctorRequest));
    }
    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(){
        doctorService.deleteDoctor();;
    }
}
