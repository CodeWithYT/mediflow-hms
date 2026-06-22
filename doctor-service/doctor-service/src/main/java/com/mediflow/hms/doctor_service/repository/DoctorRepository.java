package com.mediflow.hms.doctor_service.repository;

import com.mediflow.hms.doctor_service.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface DoctorRepository extends JpaRepository<Doctor, UUID> {
    Optional<Doctor> findByAuthUserIdAndDeletedAtIsNull (UUID authUserId);
    Boolean existsByDoctorLicenseNumber(String licenseNumber);
}
