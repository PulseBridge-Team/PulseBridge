package com.pulsebridge.service.impl;

import com.pulsebridge.exception.ResourceNotFoundException;
import com.pulsebridge.model.Appointment;
import com.pulsebridge.model.Doctor;
import com.pulsebridge.model.Patient;
import com.pulsebridge.repository.AppointmentRepository;
import com.pulsebridge.repository.DoctorRepository;
import com.pulsebridge.repository.PatientRepository;
import com.pulsebridge.service.AppointmentService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PatientRepository patientRepository,
                                  DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public Appointment book(Long patientId, Long doctorId, LocalDate date,
                            String timeSlot, String reason) {
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Choose today or a future date.");
        }
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found: " + doctorId));
        return appointmentRepository.save(new Appointment(patient, doctor, date, timeSlot, reason));
    }

    @Override
    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }
}
