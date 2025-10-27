package com.company.hrms.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync
public class AsyncConfig {
    // Spring Boot's default async executor is configured in application.properties
    // You can customize the executor here if needed
}
