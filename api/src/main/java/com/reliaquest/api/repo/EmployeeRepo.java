package com.reliaquest.api.repo;

import com.reliaquest.api.exception.ExternalClientException;
import com.reliaquest.api.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo {
    List<Employee> findAll();

    Employee findById(String id);

    Employee createEmployee(Employee employee);

    Boolean deleteEmployeeById(String id) throws ExternalClientException;
}
