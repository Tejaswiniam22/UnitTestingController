package com.example.employeesystem.controller;

import com.example.employeesystem.entity.Employee;
import com.example.employeesystem.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService service;

    @Test
    void testGetEmployeeById_Success() throws Exception {
        Employee emp = new Employee(1L, "John", "IT");
        when(service.getEmployeeById(1L)).thenReturn(emp);

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.department").value("IT"));
    }

    @Test
    void testGetEmployeeById_NotFound() throws Exception {
        Mockito.when(service.getEmployeeById(99L))
                .thenThrow(new RuntimeException("Employee not found with id: 99"));

        mockMvc.perform(get("/employees/99"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string(""));
    }

    @Test
    void testGetEmployeesByDepartment() throws Exception {
        when(service.getEmployeesByDepartment("HR"))
                .thenReturn(Arrays.asList(new Employee(1L, "Alice", "HR"),
                        new Employee(2L, "Bob", "HR")));

        mockMvc.perform(get("/employees/department/HR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Alice"))
                .andExpect(jsonPath("$[1].name").value("Bob"));
    }
}
