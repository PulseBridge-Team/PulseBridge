package com.pulsebridge.service.impl;

import com.pulsebridge.exception.ResourceNotFoundException;
import com.pulsebridge.model.CampRegistration;
import com.pulsebridge.model.HealthCamp;
import com.pulsebridge.model.Patient;
import com.pulsebridge.repository.CampRegistrationRepository;
import com.pulsebridge.repository.HealthCampRepository;
import com.pulsebridge.repository.PatientRepository;
import com.pulsebridge.service.CampService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CampServiceImpl implements CampService {
    private final HealthCampRepository campRepository;
    private final PatientRepository patientRepository;
    private final CampRegistrationRepository registrationRepository;

    public CampServiceImpl(HealthCampRepository campRepository,
                           PatientRepository patientRepository,
                           CampRegistrationRepository registrationRepository) {
        this.campRepository = campRepository;
        this.patientRepository = patientRepository;
        this.registrationRepository = registrationRepository;
    }

    @Override
    public List<HealthCamp> findAllCamps() { return campRepository.findAll(); }

    @Override
    public HealthCamp saveCamp(HealthCamp camp) { return campRepository.save(camp); }

    @Override
    public List<CampRegistration> findRegistrations(Long campId) {
        if (!campRepository.existsById(campId)) {
            throw new ResourceNotFoundException("Health camp not found: " + campId);
        }
        return registrationRepository.findByCampIdOrderByRegisteredAtDesc(campId);
    }

    @Override
    @Transactional
    public CampRegistration registerPatient(Long patientId, Long campId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));
        HealthCamp camp = campRepository.findById(campId)
                .orElseThrow(() -> new ResourceNotFoundException("Health camp not found: " + campId));

        if (registrationRepository.existsByPatientIdAndCampId(patientId, campId)) {
            throw new IllegalArgumentException("This patient is already registered for this camp.");
        }
        if (camp.getRegistrations() >= camp.getCapacity()) {
            throw new IllegalArgumentException("This health camp is full.");
        }

        CampRegistration registration = registrationRepository.save(new CampRegistration(patient, camp));
        camp.setRegistrations(camp.getRegistrations() + 1);
        campRepository.save(camp);
        return registration;
    }
}
