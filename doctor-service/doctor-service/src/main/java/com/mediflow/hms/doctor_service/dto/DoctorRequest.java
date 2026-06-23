package com.mediflow.hms.doctor_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mediflow.hms.doctor_service.enums.Specialization;
import com.mediflow.hms.doctor_service.utils.validators.ValidSpecialization;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
public class DoctorRequest {
    @Size(min = 3, message = "Minimum 3 characters required")
    @NotBlank(message = "First name required")
    private String doctorFirstName;

    @Size(min = 3, message = "Minimum 3 characters required")
    @NotBlank(message = "Last name required")
    private String doctorLastName;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email required")
    private String email;

    @NotNull(message = "Specialization required")
    @ValidSpecialization
    private Set<Specialization> doctorSpecializations;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "Date of Birth must be in the past or present")
    @NotNull(message = "Date of Birth required")
    private LocalDate doctorDateOfBirth;

    @Pattern(regexp = "^[0-9]{10}$", message = "Enter a valid 10-digit license number")
    private String doctorLicenseNumber;

    private String description;
}
