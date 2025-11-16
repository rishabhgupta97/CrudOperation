package com.practice.CrudOperation;

import com.practice.CrudOperation.model.Employee;
import com.practice.CrudOperation.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initDatabase(EmployeeRepository repository) {
        return args -> {
            repository.save(new Employee("Alice Smith", "Senior Developer", "alice@example.com"));
            repository.save(new Employee("Bob Johnson", "Engineering Manager", "bob@example.com"));
            repository.save(new Employee("Carol White", "QA Lead", "carol@example.com"));
        };
    }
}
