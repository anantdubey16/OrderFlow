package com.orderflow.audit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Audit Service Spring Boot application.
 */
@SpringBootApplication
public class AuditServiceApplication {

    /**
     * Starts the Audit Service application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(AuditServiceApplication.class, args);
    }
}
