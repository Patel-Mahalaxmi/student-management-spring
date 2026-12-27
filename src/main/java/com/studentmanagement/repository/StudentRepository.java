package com.studentmanagement.repository;

import com.studentmanagement.model.Student;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface defining CRUD operations for Student records.
 */
public interface StudentRepository {

    /**
     * Saves a new student record and assigns an auto-generated ID if needed.
     */
    Student save(Student student);

    /**
     * Returns all stored students.
     */
    List<Student> findAll();

    /**
     * Finds a student by their unique ID.
     */
    Optional<Student> findById(int studentId);

    /**
     * Updates an existing student record. Returns true if updated, false if not found.
     */
    boolean update(Student student);

    /**
     * Deletes a student by ID. Returns true if deleted, false if not found.
     */
    boolean deleteById(int studentId);
}
