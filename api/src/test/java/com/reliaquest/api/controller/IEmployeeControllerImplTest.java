package com.reliaquest.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(IEmployeeController.class)
public class IEmployeeControllerImplTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    private List<Employee> employeeList;

    @BeforeEach
    public void setUp(){
        employeeList = new ArrayList<>();
        employeeList.add(new Employee("1", "John Doe", 50000, 30, "Developer", "fake1@email.com"));
        employeeList.add(new Employee("2", "Jane Doe", 60000, 28, "Designer", "fake2@email.com"));
        employeeList.add(new Employee("3", "Alice Johnson", 70000, 35, "Manager", "fake3@email.com"));
    }

    @Test
    public void shouldReturlnAllEmployees_wheGetAllEmployeesCalled() throws Exception {
        // Test implementation goes here
        when(employeeService.getAllEmployees()).thenReturn(employeeList);

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].employee_name").value("John Doe"))
                .andExpect(jsonPath("$[1].employee_name").value("Jane Doe"))
                .andExpect(jsonPath("$[2].employee_name").value("Alice Johnson"));
    }

}
