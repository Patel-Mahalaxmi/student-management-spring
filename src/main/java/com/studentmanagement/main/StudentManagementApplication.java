package com.studentmanagement.main;

import com.studentmanagement.config.AppConfig;
import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Console-based entry point for the Student Management System.
 * Boots the Core Spring IoC container using Java configuration (AppConfig)
 * and retrieves the StudentService bean from the container.
 */
public class StudentManagementApplication {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class);
             Scanner scanner = new Scanner(System.in)) {

            // Obtain the Spring-managed StudentService bean (with injected StudentRepository)
            StudentService studentService = context.getBean(StudentService.class);
            runMenu(studentService, scanner);
        }
    }

    private static void runMenu(StudentService studentService, Scanner scanner) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1 -> handleAddStudent(studentService, scanner);
                case 2 -> handleViewAllStudents(studentService);
                case 3 -> handleSearchStudentById(studentService, scanner);
                case 4 -> handleUpdateStudent(studentService, scanner);
                case 5 -> handleDeleteStudent(studentService, scanner);
                case 6 -> {
                    System.out.println("Exiting Student Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========== STUDENT MANAGEMENT SYSTEM ==========");
        System.out.println();
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println();
    }

    private static void handleAddStudent(StudentService studentService, Scanner scanner) {
        System.out.println("--- Add New Student ---");
        Student student = readStudentDetails(scanner);

        try {
            Student saved = studentService.addStudent(student);
            System.out.println("Success: Student added with ID " + saved.getStudentId() + ".");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void handleViewAllStudents(StudentService studentService) {
        System.out.println("--- All Students ---");
        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void handleSearchStudentById(StudentService studentService, Scanner scanner) {
        System.out.println("--- Search Student by ID ---");
        int studentId = readInt(scanner, "Enter Student ID: ");

        Optional<Student> found = studentService.getStudentById(studentId);
        if (found.isPresent()) {
            System.out.println("Student found: " + found.get());
        } else {
            System.out.println("Error: Student with ID " + studentId + " not found.");
        }
    }

    private static void handleUpdateStudent(StudentService studentService, Scanner scanner) {
        System.out.println("--- Update Student ---");
        int studentId = readInt(scanner, "Enter Student ID to update: ");

        Optional<Student> existing = studentService.getStudentById(studentId);
        if (existing.isEmpty()) {
            System.out.println("Error: Student with ID " + studentId + " not found.");
            return;
        }

        System.out.println("Current details: " + existing.get());
        Student updated = readStudentDetails(scanner);
        updated.setStudentId(studentId);

        try {
            boolean success = studentService.updateStudent(updated);
            if (success) {
                System.out.println("Success: Student with ID " + studentId + " updated.");
            } else {
                System.out.println("Error: Could not update student with ID " + studentId + ".");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void handleDeleteStudent(StudentService studentService, Scanner scanner) {
        System.out.println("--- Delete Student ---");
        int studentId = readInt(scanner, "Enter Student ID to delete: ");

        boolean deleted = studentService.deleteStudent(studentId);
        if (deleted) {
            System.out.println("Success: Student with ID " + studentId + " deleted.");
        } else {
            System.out.println("Error: Student with ID " + studentId + " not found.");
        }
    }

    private static Student readStudentDetails(Scanner scanner) {
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Phone Number (10 digits): ");
        String phone = scanner.nextLine();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        int yearOfStudy = readInt(scanner, "Enter Year of Study (1-6): ");

        return new Student(name, email, phone, course, department, yearOfStudy);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }
}
