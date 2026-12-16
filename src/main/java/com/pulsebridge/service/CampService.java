package com.pulsebridge.service;

import com.pulsebridge.model.CampRegistration;
import com.pulsebridge.model.HealthCamp;
import java.util.List;

public interface CampService {
    List<HealthCamp> findAllCamps();
    HealthCamp saveCamp(HealthCamp camp);
    CampRegistration registerPatient(Long patientId, Long campId);
    java.util.List<com.pulsebridge.model.CampRegistration> findRegistrations(Long campId);
}
