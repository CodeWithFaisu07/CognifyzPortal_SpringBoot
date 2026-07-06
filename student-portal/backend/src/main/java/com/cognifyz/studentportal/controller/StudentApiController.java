package com.cognifyz.studentportal.controller;

import com.cognifyz.studentportal.dto.ApiResponse;
import com.cognifyz.studentportal.dto.StudentResponseDTO;
import com.cognifyz.studentportal.model.Student;
import com.cognifyz.studentportal.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API Controller — handles all /api/students endpoints.
 *
 * Replaces routes/apiRoutes.js from the Node.js version.
 *
 * Endpoints:
 *   GET    /api/students         → Get all students
 *   GET    /api/students/{id}    → Get student by ID
 *   POST   /api/students         → Register new student
 *   PUT    /api/students/{id}    → Update student
 *   DELETE /api/students/{id}    → Delete student
 */
@Slf4j
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")  // allow frontend to call this API from any origin
public class StudentApiController {

    private final StudentService studentService;

    // ── GET /api/students ─────────────────────────────────────────
    /**
     * Returns all registered students (password excluded via DTO).
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponseDTO>>> getAllStudents() {
        List<StudentResponseDTO> students = studentService.getAllStudents();
        return ResponseEntity.ok(
                ApiResponse.ok("Fetched " + students.size() + " students.", students)
        );
    }

    // ── GET /api/students/{id} ────────────────────────────────────
    /**
     * Returns a single student by ID.
     * Returns 404 if not found (handled by GlobalExceptionHandler).
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getStudentById(
            @PathVariable Long id) {

        StudentResponseDTO student = studentService.getStudentById(id);
        return ResponseEntity.ok(ApiResponse.ok("Student found.", student));
    }

    // ── POST /api/students ────────────────────────────────────────
    /**
     * Registers a new student.
     *
     * @Valid triggers Jakarta Bean Validation on the Student model.
     * If validation fails, GlobalExceptionHandler returns 400 with error list.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponseDTO>> createStudent(
            @Valid @RequestBody Student student) {

        StudentResponseDTO saved = studentService.register(student);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Student registered successfully!", saved));
    }

    // ── PUT /api/students/{id} ────────────────────────────────────
    /**
     * Partial update — updates name, email, phone, and activity.
     * Password and branch/year cannot be updated via this endpoint.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> updateStudent(
            @PathVariable Long id,
            @RequestBody Student updateData) {

        StudentResponseDTO updated = studentService.updateStudent(id, updateData);
        return ResponseEntity.ok(ApiResponse.ok("Student updated successfully!", updated));
    }

    // ── DELETE /api/students/{id} ─────────────────────────────────
    /**
     * Deletes a student by ID.
     * Returns 404 if not found (handled by GlobalExceptionHandler).
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.ok("Student deleted successfully."));
    }
}
