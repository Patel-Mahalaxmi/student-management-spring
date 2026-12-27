package com.studentmanagement;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import com.studentmanagement.config.AppConfig;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.repository.StudentRepositoryImpl;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.service.StudentServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Verifies that the Core Spring IoC container loads AppConfig,
 * creates beans, and wires dependencies via constructor injection.
 */
class SpringContextTest {

    @Test
    void contextLoadsAndBeansAreInjected() {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            StudentRepository repository = context.getBean(StudentRepository.class);
            StudentService service = context.getBean(StudentService.class);

            assertNotNull(repository, "StudentRepository bean should be created");
            assertNotNull(service, "StudentService bean should be created");
            assertInstanceOf(StudentRepositoryImpl.class, repository);
            assertInstanceOf(StudentServiceImpl.class, service);

            // Verify singleton scope and that service communicates with the injected repository bean
            StudentService serviceAgain = context.getBean(StudentService.class);
            assertSame(service, serviceAgain, "Spring beans should be singletons by default");

            Student saved = service.addStudent(new Student(
                    "Divya Meesala",
                    "divya@example.com",
                    "9876543210",
                    "Core Spring",
                    "Computer Science",
                    3
            ));

            assertNotNull(repository.findById(saved.getStudentId()).orElse(null),
                    "Student saved via StudentService should be stored in the injected StudentRepository");
        }
    }
}
