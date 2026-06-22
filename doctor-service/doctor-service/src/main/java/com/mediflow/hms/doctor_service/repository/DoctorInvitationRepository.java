package com.mediflow.hms.doctor_service.repository;

import com.mediflow.hms.doctor_service.entity.DoctorInvitation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DoctorInvitationRepository extends JpaRepository<DoctorInvitation, UUID> {

}
