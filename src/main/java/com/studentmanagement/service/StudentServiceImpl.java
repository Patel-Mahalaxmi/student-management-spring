package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Business logic implementation for Student management.
 * Receives its StudentRepository dependency via constructor injection from Spring.
 */
public class StudentServiceImpl implements StudentService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\d{10}$");

    private final StudentRepository studentRepository;

    /**
     * Constructor used by Spring IoC container for constructor-based Dependency Injection.
     */
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(Student student) {
        validateStudent(student);
        Student normalized = normalizeStudent(student);
        return studentRepository.save(normalized);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getStudentById(int studentId) {
        if (studentId <= 0) {
            return Optional.empty();
        }
        return studentRepository.findById(studentId);
    }

    @Override
    public boolean updateStudent(Student student) {
        if (student == null || student.getStudentId() <= 0) {
            throw new IllegalArgumentException("Valid student ID is required for update.");
        }
        validateStudent(student);
        Student normalized = normalizeStudent(student);
        return studentRepository.update(normalized);
    }

    @Override
    public boolean deleteStudent(int studentId) {
        if (studentId <= 0) {
            return false;
        }
        return studentRepository.deleteById(studentId);
    }

    private void validateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student details cannot be null.");
        }
        if (isBlank(student.getStudentName())) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (isBlank(student.getEmail()) || !EMAIL_PATTERN.matcher(student.getEmail().trim()).matches()) {
            throw new IllegalArgumentException("Please provide a valid email address.");
        }
        if (isBlank(student.getPhoneNumber()) || !PHONE_PATTERN.matcher(student.getPhoneNumber().trim()).matches()) {
            throw new IllegalArgumentException("Phone number must contain exactly 10 digits.");
        }
        if (isBlank(student.getCourse())) {
            throw new IllegalArgumentException("Course cannot be empty.");
        }
        if (isBlank(student.getDepartment())) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        if (student.getYearOfStudy() < 1 || student.getYearOfStudy() > 6) {
            throw new IllegalArgumentException("Year of study must be between 1 and 6.");
        }
    }

    private Student normalizeStudent(Student student) {
        return new Student(
                student.getStudentId(),
                student.getStudentName().trim(),
                student.getEmail().trim(),
                student.getPhoneNumber().trim(),
                student.getCourse().trim(),
                student.getDepartment().trim(),
                student.getYearOfStudy()
        );
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
