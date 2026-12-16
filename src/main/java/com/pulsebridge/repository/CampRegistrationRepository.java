package com.pulsebridge.repository;

import com.pulsebridge.model.CampRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CampRegistrationRepository extends JpaRepository<CampRegistration, Long> {
    boolean existsByPatientIdAndCampId(Long patientId, Long campId);
    List<CampRegistration> findByCampIdOrderByRegisteredAtDesc(Long campId);
}
