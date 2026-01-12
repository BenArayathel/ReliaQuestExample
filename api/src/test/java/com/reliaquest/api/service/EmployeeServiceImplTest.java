package com.reliaquest.api.service;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.repo.EmployeeRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepo employeeRepo;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private List<Employee> employeeList;

    @BeforeEach
    public void setUp() {

        employeeList = new ArrayList<>();
        employeeList.add(new Employee("1", "John Doe", 50000, 30, "Developer", "fake1@email.com"));
        employeeList.add(new Employee("2", "Jane Doe", 60000, 28, "Designer", "fake2@email.com"));
        employeeList.add(new Employee("3", "Alice Johnson", 70000, 35, "Manager", "fake3@email.com"));
    }

    @Test
    public void testGetAllEmployees() {
        // Test implementation goes here
        when(employeeRepo.findAll()).thenReturn(employeeList);

        List<Employee> result = employeeService.getAllEmployees();
        assertEquals(3, result.size());
        assertEquals("John Doe", result.get(0).getEmployeeName());
        assertEquals("Jane Doe", result.get(1).getEmployeeName());
        assertEquals("Alice Johnson", result.get(2).getEmployeeName());
    }

    @Test
    public void givenMatchingName_whenGetEmployeesByNameSearch_thenReturnFilteredList() {
        // Test implementation goes here
        String searchString = "Jane";
        when(employeeRepo.findAll()).thenReturn(employeeList);

        List<Employee> result = employeeService.getEmployeesByNameSearch(searchString);
        assertEquals(1, result.size());
        assertEquals("Jane Doe", result.get(0).getEmployeeName());

        String searchString2 = "doe";
        List<Employee> result2 = employeeService.getEmployeesByNameSearch(searchString2);
        assertEquals(2, result2.size());


    }

    @Test
    public void givenNoMatchingName_whenGetEmployeesByNameSearch_thenReturnEmptyList() {
        // Test implementation goes here
    }

    @Test
    public void givenValidId_whenGetEmployeeById_thenReturnEmployee() {
        // Test implementation goes here
    }

    @Test
    public void givenInvalidId_whenGetEmployeeById_thenReturnNull() {
        // Test implementation goes here
    }

    @Test
    public void testGetHighestSalaryOfEmployees() {
        // Test implementation goes here
    }

    @Test
    public void testGetTopTenHighestEarningEmployeeNames() {
        // Test implementation goes here
    }

    @Test
    public void givenNEmployees_whenGetHighestSalaryOfEmployees_thenReturnNHighestSalary() {
        // Test implementation goes here
    }

    @Test
    public void shouldCreateEmployee_WenValidEmployeeProvided() {
        // Test implementation goes here
    }

    @Test
    public void givenInvalidEmployee_whenCreateEmployee_thenThrowException() {
        // Test implementation goes here
    }

    @Test
    public void givenValidId_whenDeleteEmployee_thenEmployeeDeleted() {
        // Test implementation goes here
    }

    @Test
    public void givenInvalidId_whenDeleteEmployee_thenReturnNull() {
        // Test implementation goes here
    }

}
