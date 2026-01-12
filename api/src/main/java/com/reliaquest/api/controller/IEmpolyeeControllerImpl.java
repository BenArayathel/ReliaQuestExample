package com.reliaquest.api.controller;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class IEmpolyeeControllerImpl implements IEmployeeController<Employee, Employee>{

    @Autowired
    private EmployeeService employeeService;

    @Override
    @GetMapping("")
    public ResponseEntity<List<Employee>> getAllEmployees() {

        log.info("Get All Employees called.");

        List<Employee> employees = employeeService.getAllEmployees();

        return ResponseEntity.ok(employees);
    }

    @Override
    @GetMapping("/search/{searchString}")
    public ResponseEntity<List<Employee>> getEmployeesByNameSearch(@PathVariable("searchString") String searchString) {

        log.info("Get Employees By Name Search called with search string: {}", searchString);

        List<Employee> employees = employeeService.getEmployeesByNameSearch(searchString);

        return ResponseEntity.ok(employees);
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") String id) {

        log.info("Get Employee by id called: {}", id);

        Employee employee = employeeService.getEmployeeById(id);

        ResponseEntity<Employee> response;

        if (employee == null) {
            response = new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            response = ResponseEntity.ok(employee);
        }

        return response;
    }

    @Override
    @GetMapping("/highestSalary")
    public ResponseEntity<Integer> getHighestSalaryOfEmployees() {

        log.info("Get Highest Salary of Employees called.");

        Integer highestSalary = employeeService.getHighestSalaryOfEmployees();
        return ResponseEntity.ok(highestSalary);
    }

    @Override
    @GetMapping("/topTenHighestEarningEmployeeNames")
    public ResponseEntity<List<String>> getTopTenHighestEarningEmployeeNames() {

        log.info("Get Top Ten Highest Earning Employees called.");

        List<String> topTenNames = employeeService.getTopTenHighestEarningEmployeeNames();
        return ResponseEntity.ok(topTenNames);
    }

    @Override
    @PostMapping()
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employeeInput) {

        log.info("Create Employee called: {}", employeeInput);

        Employee createdEmployee = employeeService.createEmployee(employeeInput);

        ResponseEntity<Employee> response;

        if (createdEmployee == null) {
            response = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(employeeInput);
        }else{
            response = ResponseEntity.ok(createdEmployee);
        }
        return ResponseEntity.ok(createdEmployee);
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable("id") String id) {

        log.info("Delete Employee called: {}", id);

        Boolean deleteOutcome = employeeService.deleteEmployeeById(id);

        ResponseEntity<String> response;

        if(!deleteOutcome){
            response = ResponseEntity.status(HttpStatus.NOT_FOUND).body("Delete Failed for id: " + id);
        } else{
            response = ResponseEntity.ok("Delete Successful: " + deleteOutcome);
        }
        return response;
    }
}
