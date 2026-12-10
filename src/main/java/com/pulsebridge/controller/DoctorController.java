package com.pulsebridge.controller;

import com.pulsebridge.model.Doctor;
import com.pulsebridge.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) { this.doctorService = doctorService; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Doctor addDoctor(@Valid @RequestBody Doctor doctor) { return doctorService.save(doctor); }

    @GetMapping
    public List<Doctor> getDoctors() { return doctorService.findAll(); }
}
