package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import java.util.List;
import java.util.Optional;

/**
 * Service interface defining business operations for managing students.
 */
public interface StudentService {

    Student addStudent(Student student);

    List<Student> getAllStudents();

    Optional<Student> getStudentById(int studentId);

    boolean updateStudent(Student student);

    boolean deleteStudent(int studentId);
}
