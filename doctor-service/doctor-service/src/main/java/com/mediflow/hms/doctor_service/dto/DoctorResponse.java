package com.mediflow.hms.doctor_service.dto;

import com.mediflow.hms.doctor_service.enums.DoctorStatus;
import com.mediflow.hms.doctor_service.enums.Specialization;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
public class DoctorResponse {
    private UUID doctorId;

    private UUID authUserId;

    private String doctorFirstName;

    private String doctorLastName;

    private Set<Specialization> doctorSpecializations;

    private LocalDate doctorDateOfBirth;

    private String doctorLicenseNumber;

    private DoctorStatus status;

    private String description;
}
