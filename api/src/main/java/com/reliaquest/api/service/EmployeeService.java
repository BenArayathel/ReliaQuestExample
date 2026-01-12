package com.reliaquest.api.service;

import com.reliaquest.api.model.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getAllEmployees();

    List<Employee> getEmployeesByNameSearch(String searchString);

    Employee getEmployeeById(String id);

    Integer getHighestSalaryOfEmployees();

    List<String> getTopTenHighestEarningEmployeeNames();

    Employee createEmployee(Employee employee);

    Boolean deleteEmployeeById(String id);

    List<Employee> getTopEarningEmployees(int i);
}
