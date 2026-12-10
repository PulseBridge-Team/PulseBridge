package com.pulsebridge.service;

import com.pulsebridge.repository.AppointmentRepository;
import com.pulsebridge.repository.CampRegistrationRepository;
import com.pulsebridge.repository.DoctorRepository;
import com.pulsebridge.repository.PatientRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

@Service
public class ReportService {
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final CampRegistrationRepository campRegistrationRepository;

    public ReportService(PatientRepository patientRepository, DoctorRepository doctorRepository,
                         AppointmentRepository appointmentRepository,
                         CampRegistrationRepository campRegistrationRepository) {
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
        this.campRegistrationRepository = campRegistrationRepository;
    }

    @Async("reportExecutor")
    public CompletableFuture<String> generateSummary() {
        String report = "PULSEBRIDGE SUMMARY REPORT\n" +
                "Generated: " + LocalDateTime.now() + "\n\n" +
                "Total patients: " + patientRepository.count() + "\n" +
                "Total doctors: " + doctorRepository.count() + "\n" +
                "Total appointments: " + appointmentRepository.count() + "\n" +
                "SDG 3 health camp registrations: " + campRegistrationRepository.count() + "\n";
        return CompletableFuture.completedFuture(report);
    }
}
