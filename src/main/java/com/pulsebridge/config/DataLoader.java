package com.pulsebridge.config;

import com.pulsebridge.model.Doctor;
import com.pulsebridge.model.HealthCamp;
import com.pulsebridge.repository.DoctorRepository;
import com.pulsebridge.repository.HealthCampRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadSampleData(DoctorRepository doctors, HealthCampRepository camps) {
        return args -> {
            if (doctors.count() == 0) {
                doctors.save(new Doctor("Ananya Rao", 42, "9000000001", "ananya@pulsebridge.demo",
                        "General Physician", "Mon-Fri, 10 AM - 2 PM"));
                doctors.save(new Doctor("Rahul Menon", 38, "9000000002", "rahul@pulsebridge.demo",
                        "Ophthalmologist", "Tue-Sat, 11 AM - 4 PM"));
                doctors.save(new Doctor("Meera Shah", 45, "9000000003", "meera@pulsebridge.demo",
                        "Cardiologist", "Mon-Thu, 9 AM - 1 PM"));
            }
            if (camps.count() == 0) {
                camps.save(new HealthCamp("Free General Health Check-up",
                        "Basic health screening and consultation with a general physician.",
                        "Community Health Centre", LocalDate.now().plusDays(5), 50));
                camps.save(new HealthCamp("Free Eye Screening Camp",
                        "Vision screening and basic eye-care guidance.",
                        "Government Higher Primary School", LocalDate.now().plusDays(9), 40));
                camps.save(new HealthCamp("Free Diabetes Screening",
                        "Blood sugar screening and preventive health education.",
                        "Ward 4 Community Hall", LocalDate.now().plusDays(14), 60));
            }
        };
    }
}
