
package com.pulsebridge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EnableAsync
@EnableJpaRepositories(basePackages = "com.pulsebridge.repository")
@EntityScan(basePackages = "com.pulsebridge.model")
public class PulseBridgeApplication {

    public static void main(String[] args) {
        SpringApplication.run(PulseBridgeApplication.class, args);
    }
}
