# Student Management System (Core Spring Framework)

A console-based **Student Management System** built with **Java 21**, **Core Spring Framework**, and **Maven**. This project demonstrates how the **Spring IoC (Inversion of Control) Container**, **Spring Beans**, **Java-based configuration (`@Configuration` & `@Bean`)**, and **Constructor-based Dependency Injection** work together in a clean layered architecture—without Spring Boot or any external database.

> **Storage Note:** This project uses an in-memory `ArrayList<Student>` for temporary data storage during runtime and does **not** use a database (no MySQL, PostgreSQL, Hibernate, or JPA).

---

## Features

1. **Add Student** — Creates a new student record with an auto-generated ID and input validation.
2. **View All Students** — Displays all students currently stored in memory.
3. **Search Student by ID** — Looks up a student by their unique ID and handles missing records gracefully.
4. **Update Student** — Updates an existing student's details by ID.
5. **Delete Student** — Removes a student record by ID with clear feedback.
6. **Exit Application** — Gracefully closes the Spring `AnnotationConfigApplicationContext` and exits.

---

## Technologies Used

- **Java 21** (LTS)
- **Core Spring Framework** (`spring-context` 6.2.1)
- **Apache Maven** (3.10.3)
- **JUnit 5** (`junit-jupiter` 5.11.4)

---

## Core Spring Concepts Explained

### 1. Core Spring Framework
The **Core Spring Framework** provides the foundational **IoC container** that manages Java objects (called **beans**) and wires their dependencies together. Unlike Spring Boot, Core Spring requires explicit configuration and manual startup of the application context (`AnnotationConfigApplicationContext`), making it ideal for learning how Spring works under the hood.

### 2. Inversion of Control (IoC) & Dependency Injection (DI)
- **Inversion of Control (IoC):** Instead of your `main` method creating `StudentRepositoryImpl` and `StudentServiceImpl` with `new`, the **Spring IoC container** creates, configures, and manages their lifecycle.
- **Constructor-based Dependency Injection (DI):** `StudentServiceImpl` requires a `StudentRepository` to store and retrieve students. Rather than instantiating `new StudentRepositoryImpl()` inside `StudentServiceImpl`, it accepts `StudentRepository` through its constructor:
  ```java
  public StudentServiceImpl(StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
  }
  ```
  Spring automatically passes the `StudentRepository` bean into `StudentServiceImpl` when creating the service bean.

### 3. Spring Beans
A **Spring Bean** is any Java object instantiated, assembled, and managed by the Spring IoC container. In this project:
- `studentRepository` (`StudentRepositoryImpl`) is a Spring Bean.
- `studentService` (`StudentServiceImpl`) is a Spring Bean.
By default, Spring beans use **singleton** scope (one shared instance per container).

### 4. Java-Based Configuration (`@Configuration` & `@Bean`)
Instead of XML configuration, `AppConfig` uses Java annotations:
- `@Configuration` marks `AppConfig` as a source of bean definitions.
- `@Bean` on a method tells Spring to register the returned object in the IoC container.
- `AnnotationConfigApplicationContext(AppConfig.class)` boots the Spring container from `AppConfig`.

---

## Project Architecture

The application follows a clean 4-layer architecture:

1. **Model (`com.studentmanagement.model`)** — `Student` POJO with encapsulated fields, constructors, getters/setters, and `toString()`.
2. **Repository (`com.studentmanagement.repository`)** — `StudentRepository` interface and `StudentRepositoryImpl` using an `ArrayList<Student>` for in-memory CRUD operations and auto-generated IDs.
3. **Service (`com.studentmanagement.service`)** — `StudentService` interface and `StudentServiceImpl` handling business rules and input validation (non-empty name/course/department, valid email format, 10-digit phone number, year of study `1–6`).
4. **Configuration & Main (`com.studentmanagement.config`, `com.studentmanagement.main`)** — `AppConfig` wires beans, and `StudentManagementApplication` retrieves `StudentService` from the Spring container to run the console menu.

---

## Folder Structure

```text
student-management-spring/
├── pom.xml
├── .gitignore
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── studentmanagement/
│   │               ├── config/
│   │               │   └── AppConfig.java
│   │               ├── main/
│   │               │   └── StudentManagementApplication.java
│   │               ├── model/
│   │               │   └── Student.java
│   │               ├── repository/
│   │               │   ├── StudentRepository.java
│   │               │   └── StudentRepositoryImpl.java
│   │               └── service/
│   │                   ├── StudentService.java
│   │                   └── StudentServiceImpl.java
│   └── test/
│       └── java/
│           └── com/
│               └── studentmanagement/
│                   ├── SpringContextTest.java
│                   └── StudentServiceTest.java
```

---

## Maven Installation & Execution Instructions

### Prerequisites
- **Java 21** installed (`java -version`)
- **Apache Maven** installed (`mvn -version`)

### Build and Run Tests
```bash
cd C:\Users\HP\student-management-spring
mvn clean test
```

### Package JAR
```bash
mvn clean package
```

### Run the Console Application
Using Maven Exec Plugin:
```bash
mvn exec:java
```

---

## Sample Console Output

```text
========== STUDENT MANAGEMENT SYSTEM ==========

1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Exit

Enter your choice: 1
--- Add New Student ---
Enter Student Name: Divya Meesala
Enter Email: divya@example.com
Enter Phone Number (10 digits): 9876543210
Enter Course: Core Spring
Enter Department: Computer Science
Enter Year of Study (1-6): 3
Success: Student added with ID 1.

========== STUDENT MANAGEMENT SYSTEM ==========

1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Exit

Enter your choice: 2
--- All Students ---
Student [ID=1, Name='Divya Meesala', Email='divya@example.com', Phone='9876543210', Course='Core Spring', Department='Computer Science', Year=3]
```

---

## Testing Instructions

JUnit 5 tests are located in `src/test/java/com/studentmanagement/`:
- `SpringContextTest`: Verifies that `AnnotationConfigApplicationContext` loads `AppConfig`, creates `StudentRepository` and `StudentService` beans, and injects dependencies correctly.
- `StudentServiceTest`: Verifies add, view all, search by ID, update, delete, invalid input rejection, student-not-found handling, and duplicate ID prevention.

Run all tests with:
```bash
mvn clean test
```
