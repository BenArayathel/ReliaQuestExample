package com.reliaquest.api.service;

import com.reliaquest.api.exception.EmployeeNotFoundException;
import com.reliaquest.api.exception.ExternalClientException;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.repo.EmployeeRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;


    @Override
    public List<Employee> getAllEmployees() {

        return employeeRepo.findAll();
    }

    @Override
    public List<Employee> getEmployeesByNameSearch(String searchString) {

        List<Employee> filteredEmployeeList;

        try{
            List<Employee> employees = employeeRepo.findAll();
            filteredEmployeeList= employees.stream()
                    .filter(employee -> employee.getEmployeeName().toLowerCase().contains(searchString.toLowerCase())).toList();
        }catch(EmployeeNotFoundException e){
            filteredEmployeeList = null;
            log.error("Employee not found.");
        }catch(ExternalClientException e){
            filteredEmployeeList = null;
            log.error("External client error: {}", e.getMessage());
        }
        return filteredEmployeeList;
    }

    @Override
    public Employee getEmployeeById(String id) {

        Employee employee;
        try {
             employee = employeeRepo.findById(id);
        } catch(EmployeeNotFoundException e){
            log.error("Employee not found.");
            employee = null;
        }catch(ExternalClientException e){
            employee = null;
            log.error("External client error: {}", e.getMessage());
        }

        return employee;
    }

    @Override
    public Integer getHighestSalaryOfEmployees() {

        List<Employee> highestEarningEmployee = this.getTopEarningEmployees(1);

        return highestEarningEmployee.get(0).getEmployeeSalary();
    }

    @Override
    public List<String> getTopTenHighestEarningEmployeeNames() {

        List<Employee> topTenHighestEarningEmployeeNames = this.getTopEarningEmployees(10);

        List<String> employeesNames = topTenHighestEarningEmployeeNames.stream().map(Employee::getEmployeeName).toList();

        return employeesNames;
    }

    @Override
    public Employee createEmployee(Employee employee) {

        Employee newEmployee = employeeRepo.createEmployee(employee);

        return newEmployee;
    }

    @Override
    public Boolean deleteEmployeeById(String id) {

        Boolean deleteOutcome  =  employeeRepo.deleteEmployeeById(id);
        return deleteOutcome;
    }

    @Override
    public List<Employee> getTopEarningEmployees(int i) {

        List<Employee> topEarningEmployees;
        try{
            List<Employee> employees = employeeRepo.findAll();
            employees.sort((e1, e2) -> e2.getEmployeeSalary().compareTo(e1.getEmployeeSalary()));
            topEarningEmployees = employees.subList(0, i);
        }catch(EmployeeNotFoundException e){
            log.error("Employee not found.");
            topEarningEmployees = null;
        }catch(ExternalClientException e){
            log.error("External client error: {}", e.getMessage());
            topEarningEmployees = null;
        }

        return topEarningEmployees;
    }
}
