package com.example.employeesystem.service;

import com.example.employeesystem.entity.Employee;
import com.example.employeesystem.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void testGetEmployeeById_Found() {
        Employee emp = new Employee(1L, "John", "IT");
        when(repository.findById(1L)).thenReturn(Optional.of(emp));

        Employee result = service.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("John", result.getName());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testGetEmployeeById_NotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getEmployeeById(99L));

        assertEquals("Employee not found with id: 99", ex.getMessage());
    }

    @Test
    void testGetEmployeesByDepartment() {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "Alice", "HR"),
                new Employee(2L, "Bob", "HR")
        );
        when(repository.findByDepartment("HR")).thenReturn(employees);

        List<Employee> result = service.getEmployeesByDepartment("HR");

        assertEquals(2, result.size());
        assertEquals("Alice", result.get(0).getName());
    }
}
