package com.studentmanagement.config;

import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.repository.StudentRepositoryImpl;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.service.StudentServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Java-based Spring configuration class.
 * Defines Spring-managed beans and wires dependencies using constructor injection.
 */
@Configuration
public class AppConfig {

    /**
     * Registers StudentRepositoryImpl as a Spring singleton bean.
     */
    @Bean
    public StudentRepository studentRepository() {
        return new StudentRepositoryImpl();
    }

    /**
     * Registers StudentServiceImpl as a Spring bean and injects
     * the StudentRepository bean through its constructor.
     */
    @Bean
    public StudentService studentService(StudentRepository studentRepository) {
        return new StudentServiceImpl(studentRepository);
    }
}
