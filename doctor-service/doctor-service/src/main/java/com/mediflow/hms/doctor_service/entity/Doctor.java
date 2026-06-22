package com.mediflow.hms.doctor_service.entity;

import com.mediflow.hms.doctor_service.enums.DoctorStatus;
import com.mediflow.hms.doctor_service.enums.Specialization;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "doctors")
public class Doctor extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID doctorId;

    @Column(unique = true)
    private UUID authUserId;

    @Column(nullable = false)
    private String doctorFirstName;

    @Column(nullable = false)
    private String doctorLastName;

    @Column(name = "specializations", nullable = false)
    @Enumerated(EnumType.STRING)
    @ElementCollection
    @CollectionTable(
            name = "doctor_specializations",
            joinColumns = @JoinColumn(name = "doctor_id"),
            indexes = {
                    @Index(name = "idx_doctor_specialization",
                            columnList = "specializations"
                    )
            }
    )
    private Set<Specialization> doctorSpecializations;

    @Column(nullable = false)
    private LocalDate doctorDateOfBirth;

    @Column(nullable = false, unique = true)
    private String doctorLicenseNumber;

    @NotNull(message = "doctor status required")
    @Enumerated(EnumType.STRING)
    private DoctorStatus status;

    private String description;
}
