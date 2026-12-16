package com.pulsebridge.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "health_camps")
public class HealthCamp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;
    private String description;
    private String location;
    private LocalDate campDate;
    private int capacity;
    private int registrations;
    private boolean freeOfCost = true;

    public HealthCamp() { }

    public HealthCamp(String title, String description, String location,
                      LocalDate campDate, int capacity) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.campDate = campDate;
        this.capacity = capacity;
        this.registrations = 0;
        this.freeOfCost = true;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public LocalDate getCampDate() { return campDate; }
    public int getCapacity() { return capacity; }
    public int getRegistrations() { return registrations; }
    public boolean isFreeOfCost() { return freeOfCost; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setLocation(String location) { this.location = location; }
    public void setCampDate(LocalDate campDate) { this.campDate = campDate; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setFreeOfCost(boolean freeOfCost) { this.freeOfCost = freeOfCost; }
    public void setRegistrations(int registrations) { this.registrations = registrations; }
}
