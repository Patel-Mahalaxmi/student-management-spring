package com.studentmanagement.repository;

import com.studentmanagement.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * In-memory implementation of StudentRepository backed by an ArrayList.
 * Handles automatic ID generation and prevents duplicate student IDs.
 */
public class StudentRepositoryImpl implements StudentRepository {

    private final List<Student> students = new ArrayList<>();
    private int nextId = 1;

    @Override
    public Student save(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        Student toStore = new Student(student);

        if (toStore.getStudentId() > 0) {
            boolean duplicateExists = students.stream()
                    .anyMatch(existing -> existing.getStudentId() == toStore.getStudentId());
            if (duplicateExists) {
                throw new IllegalArgumentException(
                        "Duplicate student ID: " + toStore.getStudentId()
                );
            }
            if (toStore.getStudentId() >= nextId) {
                nextId = toStore.getStudentId() + 1;
            }
        } else {
            toStore.setStudentId(nextId++);
        }

        students.add(toStore);
        return new Student(toStore);
    }

    @Override
    public List<Student> findAll() {
        List<Student> copy = new ArrayList<>(students.size());
        for (Student student : students) {
            copy.add(new Student(student));
        }
        return copy;
    }

    @Override
    public Optional<Student> findById(int studentId) {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return Optional.of(new Student(student));
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean update(Student updatedStudent) {
        if (updatedStudent == null) {
            return false;
        }

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == updatedStudent.getStudentId()) {
                students.set(i, new Student(updatedStudent));
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteById(int studentId) {
        return students.removeIf(student -> student.getStudentId() == studentId);
    }
}
