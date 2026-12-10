package com.pulsebridge.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "camp_registrations", uniqueConstraints =
        @UniqueConstraint(columnNames = {"patient_id", "camp_id"}))
public class CampRegistration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Patient patient;

    @ManyToOne(optional = false)
    private HealthCamp camp;

    private LocalDateTime registeredAt = LocalDateTime.now();

    public CampRegistration() { }
    public CampRegistration(Patient patient, HealthCamp camp) {
        this.patient = patient;
        this.camp = camp;
        this.registeredAt = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Patient getPatient() { return patient; }
    public HealthCamp getCamp() { return camp; }
    public LocalDateTime getRegisteredAt() { return registeredAt; }
}
