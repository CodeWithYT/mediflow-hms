package com.mediflow.hms.patient_service.dto;

import com.mediflow.hms.patient_service.enums.BloodGroup;
import com.mediflow.hms.patient_service.enums.Gender;
import com.mediflow.hms.patient_service.enums.MaritalStatus;
import com.mediflow.hms.patient_service.utils.validators.ValidBloodGroup;
import com.mediflow.hms.patient_service.utils.validators.ValidGender;
import com.mediflow.hms.patient_service.utils.validators.ValidMaritalStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdatePatientRequest {
    @Size(min = 3, message = "Minimum 3 characters required")
    @Pattern(regexp = "^[A-Za-z]+$", message = "Only alphabets are allowed")
    private String patientFirstName;

    @Size(min = 3, message = "Minimum 3 characters required")
    @Pattern(regexp = "^[A-Za-z]+$", message = "Only alphabets are allowed")
    private String patientLastName;

    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit Indian mobile number")
    @NotBlank(message = "Phone number required")
    private String patientPhoneNumber;

    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit Indian mobile number")
    private String PatientEmergencyPhoneNumber;

    @PastOrPresent(message = "Date of Birth must be in the past or present")
    @NotNull(message = "Date of Birth required")
    private LocalDate patientDob;

    private String address;

    @ValidGender
    @NotNull(message = "Gender required")
    private Gender gender;

    @ValidMaritalStatus
    @NotNull(message = "Marital status required")
    private MaritalStatus maritalStatus;

    @ValidBloodGroup
    @NotNull(message = "Blood group required")
    private BloodGroup bloodGroup;
}
