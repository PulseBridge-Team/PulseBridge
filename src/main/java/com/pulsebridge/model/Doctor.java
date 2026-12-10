package com.pulsebridge.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctors")
public class Doctor extends Person {
    private String specialization;
    private String availability;

    protected Doctor() { }

    public Doctor(String name, int age, String phone, String email,
                  String specialization, String availability) {
        super(name, age, phone, email);
        this.specialization = specialization;
        this.availability = availability;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    @Override
    public String getPersonType() { return "DOCTOR"; }
}
