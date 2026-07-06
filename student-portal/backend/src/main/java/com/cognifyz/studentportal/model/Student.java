package com.cognifyz.studentportal.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Student entity — holds all registration data.
 * Stored in-memory (no DB) using ConcurrentHashMap in StudentRepository.
 *
 * Validation is handled by Jakarta Bean Validation annotations.
 * These replace the express-validator middleware from the Node.js version.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    /** Auto-generated unique ID — replaces MongoDB ObjectId */
    private Long id;

    @NotBlank(message = "Name is required.")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters.")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Name must contain letters only.")
    private String name;

    @NotBlank(message = "Email is required.")
    @Email(message = "Please enter a valid email address.")
    private String email;

    @NotBlank(message = "Phone number is required.")
    @Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Phone must be a valid 10-digit Indian mobile number."
    )
    private String phone;

    @NotBlank(message = "Branch is required.")
    private String branch;

    @NotNull(message = "Year of study is required.")
    @Min(value = 1, message = "Year must be between 1 and 4.")
    @Max(value = 4, message = "Year must be between 1 and 4.")
    private Integer year;

    private String activity;

    /**
     * Password — validated with regex for strong password policy.
     * Minimum 8 characters, must include: uppercase, lowercase, digit, special character.
     * In production: hash this with BCrypt before storing.
     */
    @NotBlank(message = "Password is required.")
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
        message = "Password must be 8+ characters with uppercase, lowercase, digit, and special character (@$!%*?&)."
    )
    private String password;

    /** Timestamp set automatically when student is created */
    private String registeredAt;

    /**
     * Sets registeredAt to current timestamp in IST-friendly format.
     * Called by StudentService before saving.
     */
    public void stampRegistrationTime() {
        this.registeredAt = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm:ss"));
    }
}
