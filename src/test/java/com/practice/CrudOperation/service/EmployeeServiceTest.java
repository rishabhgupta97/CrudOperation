package com.practice.CrudOperation.service;

import com.practice.CrudOperation.model.Employee;
import com.practice.CrudOperation.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllEmployees() {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Dev", "alice@example.com"),
                new Employee("Bob", "QA", "bob@example.com"));
        when(employeeRepository.findAll()).thenReturn(employees);
        List<Employee> result = employeeService.getAllEmployees();
        assertEquals(2, result.size());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    void testGetEmployeeById() {
        Employee employee = new Employee("Alice", "Dev", "alice@example.com");
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        Optional<Employee> result = employeeService.getEmployeeById(1L);
        assertTrue(result.isPresent());
        assertEquals("Alice", result.get().getName());
    }

    @Test
    void testCreateEmployee() {
        Employee employee = new Employee("Alice", "Dev", "alice@example.com");
        when(employeeRepository.save(employee)).thenReturn(employee);
        Employee result = employeeService.createEmployee(employee);
        assertEquals("Alice", result.getName());
    }

    @Test
    void testUpdateEmployee() {
        Employee existing = new Employee("Alice", "Dev", "alice@example.com");
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(employeeRepository.save(any(Employee.class))).thenReturn(existing);
        Employee update = new Employee("Alice Updated", "Lead", "alice@new.com");
        Employee result = employeeService.updateEmployee(1L, update);
        assertEquals("Alice Updated", result.getName());
        assertEquals("Lead", result.getRole());
        assertEquals("alice@new.com", result.getEmail());
    }

    @Test
    void testDeleteEmployee() {
        doNothing().when(employeeRepository).deleteById(1L);
        employeeService.deleteEmployee(1L);
        verify(employeeRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetEmployeesPaginated() {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Dev", "alice@example.com"),
                new Employee("Bob", "QA", "bob@example.com"));
        Pageable pageable = PageRequest.of(0, 2);
        Page<Employee> page = new PageImpl<>(employees, pageable, employees.size());
        when(employeeRepository.findAll(pageable)).thenReturn(page);
        Page<Employee> result = employeeService.getEmployeesPaginated(pageable);
        assertEquals(2, result.getContent().size());
    }
}
