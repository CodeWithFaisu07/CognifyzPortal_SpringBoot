package com.cognifyz.studentportal.dto;

import com.cognifyz.studentportal.model.Student;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Student API responses.
 *
 * Why DTO?
 * - Never expose the password field in API responses (security best practice).
 * - Gives us control over what the frontend receives.
 * - Decouples the internal model from the API contract.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String branch;
    private Integer year;
    private String activity;
    private String registeredAt;

    /**
     * Static factory method: converts a Student entity to a safe DTO.
     * Password is intentionally excluded.
     */
    public static StudentResponseDTO from(Student student) {
        return StudentResponseDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .branch(student.getBranch())
                .year(student.getYear())
                .activity(student.getActivity() == null || student.getActivity().isBlank()
                        ? "None" : student.getActivity())
                .registeredAt(student.getRegisteredAt())
                .build();
    }
}
