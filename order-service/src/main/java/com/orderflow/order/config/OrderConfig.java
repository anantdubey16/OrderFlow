package com.orderflow.order.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Core configuration for the Order Service.
 */
@Configuration
@EnableScheduling
public class OrderConfig {

    /**
     * Creates the shared Jackson object mapper.
     *
     * @return configured object mapper
     */
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
