package com.klu.scholarship;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.klu.scholarship")
public class ScholarshipBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScholarshipBackendApplication.class, args);
    }
}