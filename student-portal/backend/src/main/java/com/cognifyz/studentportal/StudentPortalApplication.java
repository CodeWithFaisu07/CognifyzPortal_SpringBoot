package com.cognifyz.studentportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Cognifyz Student Registration & Activity Management Portal
 * Java Spring Boot Backend — Cognifyz Technologies Internship Project
 *
 * @author Md Faisal Khan
 * @version 1.0.0
 */
@SpringBootApplication
public class StudentPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentPortalApplication.class, args);
        System.out.println("\n  ✅ Cognifyz Student Portal started successfully!");
        System.out.println("  🌐 Visit: http://localhost:8080\n");
    }
}
