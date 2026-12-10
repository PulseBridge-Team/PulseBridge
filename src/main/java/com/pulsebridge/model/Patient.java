package com.pulsebridge.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "patients")
public class Patient extends Person {
    private String address;

    protected Patient() { }

    public Patient(String name, int age, String phone, String email, String address) {
        super(name, age, phone, email);
        this.address = address;
    }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String getPersonType() { return "PATIENT"; }
}
