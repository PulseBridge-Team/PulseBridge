package com.pulsebridge.repository;

import com.pulsebridge.model.CampRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampRegistrationRepository extends JpaRepository<CampRegistration, Long> {
    boolean existsByPatientIdAndCampId(Long patientId, Long campId);
}
