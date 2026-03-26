package com.taskmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class AuditConfig {

    // ✅ Central clock for timestamps
    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}