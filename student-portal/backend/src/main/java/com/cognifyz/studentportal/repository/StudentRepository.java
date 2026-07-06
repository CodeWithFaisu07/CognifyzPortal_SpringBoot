package com.cognifyz.studentportal.repository;

import com.cognifyz.studentportal.model.Student;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory Student Repository.
 *
 * Replaces the plain JavaScript array from the Node.js version with a
 * thread-safe ConcurrentHashMap + AtomicLong ID counter.
 *
 * Data resets when the server restarts (no database).
 * To add MySQL persistence later: replace this with a JpaRepository.
 */
@Repository
public class StudentRepository {

    /** Thread-safe map: studentId → Student */
    private final Map<Long, Student> store = new ConcurrentHashMap<>();

    /** Auto-incrementing ID — thread-safe (replaces nextId++ in Node.js) */
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * Save a new student — assigns auto-generated ID and persists in memory.
     */
    public Student save(Student student) {
        long id = idCounter.getAndIncrement();
        student.setId(id);
        store.put(id, student);
        return student;
    }

    /**
     * Find all students, sorted by ID descending (newest first).
     */
    public List<Student> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparingLong(Student::getId).reversed())
                .toList();
    }

    /**
     * Find a single student by ID. Returns Optional (null-safe).
     */
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    /**
     * Update an existing student. Returns the updated student or empty if not found.
     */
    public Optional<Student> update(Long id, Student updatedData) {
        return Optional.ofNullable(store.computeIfPresent(id, (key, existing) -> {
            // Only update fields that are provided (partial update)
            if (updatedData.getName() != null && !updatedData.getName().isBlank()) {
                existing.setName(updatedData.getName().trim());
            }
            if (updatedData.getEmail() != null && !updatedData.getEmail().isBlank()) {
                existing.setEmail(updatedData.getEmail().trim().toLowerCase());
            }
            if (updatedData.getPhone() != null && !updatedData.getPhone().isBlank()) {
                existing.setPhone(updatedData.getPhone().trim());
            }
            if (updatedData.getActivity() != null) {
                existing.setActivity(updatedData.getActivity().trim());
            }
            return existing;
        }));
    }

    /**
     * Delete a student by ID. Returns true if deleted, false if not found.
     */
    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    /**
     * Returns total count of students.
     */
    public int count() {
        return store.size();
    }

    /**
     * Check if email already exists (useful for duplicate prevention).
     */
    public boolean existsByEmail(String email) {
        return store.values().stream()
                .anyMatch(s -> s.getEmail().equalsIgnoreCase(email));
    }
}
