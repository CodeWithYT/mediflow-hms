package com.mediflow.hms.patient_service.dto;

import com.mediflow.hms.patient_service.enums.BloodGroup;
import com.mediflow.hms.patient_service.enums.Gender;
import com.mediflow.hms.patient_service.enums.MaritalStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientResponse {
    private UUID patientId;

    private UUID authUserId;

    private String patientFirstName;

    private String patientLastName;

    private String patientPhoneNumber;

    private String PatientEmergencyPhoneNumber;

    private LocalDate patientDob;

    private String address;

    private Gender gender;

    private MaritalStatus maritalStatus;

    private BloodGroup bloodGroup;
}
