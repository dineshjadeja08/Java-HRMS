package com.company.hrms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class HrmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(HrmsApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("HRMS Backend API Started Successfully!");
        System.out.println("Swagger UI: http://localhost:8080/api/v1/swagger-ui.html");
        System.out.println("API Docs: http://localhost:8080/api/v1/api-docs");
        System.out.println("==============================================\n");
    }
}
