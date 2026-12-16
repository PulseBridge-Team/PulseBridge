package com.pulsebridge.controller;

import com.pulsebridge.model.CampRegistration;
import com.pulsebridge.model.HealthCamp;
import com.pulsebridge.service.CampService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/camps")
public class HealthCampController {
    private final CampService campService;
    public HealthCampController(CampService campService) { this.campService = campService; }

    public record RegistrationRequest(@NotNull Long patientId) { }

    @GetMapping
    public List<HealthCamp> getCamps() { return campService.findAllCamps(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HealthCamp addCamp(@Valid @RequestBody HealthCamp camp) { return campService.saveCamp(camp); }

    @GetMapping("/{campId}/registrations")
    public List<CampRegistration> getRegistrations(@PathVariable Long campId) {
        return campService.findRegistrations(campId);
    }

    @PostMapping("/{campId}/register")
    @ResponseStatus(HttpStatus.CREATED)
    public CampRegistration register(@PathVariable Long campId,
                                     @Valid @RequestBody RegistrationRequest request) {
        return campService.registerPatient(request.patientId(), campId);
    }
}
