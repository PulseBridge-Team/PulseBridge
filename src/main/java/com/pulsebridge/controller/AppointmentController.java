package com.pulsebridge.controller;

import com.pulsebridge.model.Appointment;
import com.pulsebridge.service.AppointmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentService appointmentService;
    public AppointmentController(AppointmentService appointmentService) { this.appointmentService = appointmentService; }

    public record AppointmentRequest(@NotNull Long patientId, @NotNull Long doctorId,
                                     @NotNull LocalDate appointmentDate,
                                     @NotBlank String timeSlot, String reason) { }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Appointment book(@Valid @RequestBody AppointmentRequest request) {
        return appointmentService.book(request.patientId(), request.doctorId(),
                request.appointmentDate(), request.timeSlot(), request.reason());
    }

    @GetMapping
    public List<Appointment> getAll() { return appointmentService.findAll(); }
}
