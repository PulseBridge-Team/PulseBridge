package com.pulsebridge.service;

import com.pulsebridge.model.Appointment;
import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {
    Appointment book(Long patientId, Long doctorId, LocalDate date, String timeSlot, String reason);
    List<Appointment> findAll();
}
