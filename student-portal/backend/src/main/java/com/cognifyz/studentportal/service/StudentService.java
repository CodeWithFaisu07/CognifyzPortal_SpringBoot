package com.cognifyz.studentportal.service;

import com.cognifyz.studentportal.dto.StudentResponseDTO;
import com.cognifyz.studentportal.exception.StudentNotFoundException;
import com.cognifyz.studentportal.model.Student;
import com.cognifyz.studentportal.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * StudentService — Business Logic Layer.
 *
 * Architecture:
 *   Controller → Service → Repository
 *
 * The controller handles HTTP concerns (request/response).
 * The service handles all business rules.
 * The repository handles data storage.
 *
 * This separation replaces the mixed logic in the Node.js controller file.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    /**
     * Register a new student.
     * - Stamps registration timestamp
     * - Normalises email to lowercase
     * - Saves to in-memory store
     */
    public StudentResponseDTO register(Student student) {
        // Normalise
        student.setEmail(student.getEmail().trim().toLowerCase());
        student.setName(student.getName().trim());
        student.setPhone(student.getPhone().trim());

        if (student.getActivity() == null || student.getActivity().isBlank()) {
            student.setActivity("None");
        }

        // Stamp registration time
        student.stampRegistrationTime();

        Student saved = studentRepository.save(student);
        log.info("New student registered: id={}, name={}", saved.getId(), saved.getName());

        return StudentResponseDTO.from(saved);
    }

    /**
     * Get all students as safe DTOs (password excluded).
     */
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(StudentResponseDTO::from)
                .toList();
    }

    /**
     * Get a single student by ID.
     * Throws StudentNotFoundException if not found (mapped to 404 by GlobalExceptionHandler).
     */
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found."));
        return StudentResponseDTO.from(student);
    }

    /**
     * Partial update — only name, email, phone, activity can be updated.
     * Password and branch/year changes are not allowed via update.
     */
    public StudentResponseDTO updateStudent(Long id, Student updateData) {
        Student updated = studentRepository.update(id, updateData)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found."));
        log.info("Student updated: id={}", id);
        return StudentResponseDTO.from(updated);
    }

    /**
     * Delete a student by ID.
     */
    public void deleteStudent(Long id) {
        boolean deleted = studentRepository.deleteById(id);
        if (!deleted) {
            throw new StudentNotFoundException("Student with ID " + id + " not found.");
        }
        log.info("Student deleted: id={}", id);
    }

    /**
     * Returns the total number of registered students.
     */
    public int getTotalCount() {
        return studentRepository.count();
    }
}
