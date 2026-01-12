package com.reliaquest.api.repo;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.reliaquest.api.exception.EmployeeNotFoundException;
import com.reliaquest.api.exception.ExternalClientException;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.RepoEmployeeDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@Repository
public class EmployeeRepoImpl implements EmployeeRepo {

    @Autowired
    RestClient restClient;

    ObjectMapper mapper = new ObjectMapper();

    @Override
    public List<Employee> findAll() throws ExternalClientException {

        List<Employee> employeeList;
        try {
            log.info("Getting all employees from external API.");

            JsonNode response = restClient.get()
                    .uri("/employee")
                    .retrieve()
                    .body(JsonNode.class);

            employeeList = mapper.convertValue(
                    response.get("data"),
                    mapper.getTypeFactory().constructCollectionType(List.class, Employee.class)
            );
            log.info("Returning employees: {}", employeeList);
        }
        catch(EmployeeNotFoundException e){
            throw new EmployeeNotFoundException("No employees found.");
        }
        catch (Exception e) {
            throw new ExternalClientException(e.getMessage());
        }

        return employeeList;
    }

    @Override
    public Employee findById(String id) throws ExternalClientException {

        Employee employee;

        try {
            log.info("Getting employee by id from external API: {}", id);
            JsonNode response = restClient.get()
                    .uri("/employee/{id}", id)
                    .retrieve()
                    .body(JsonNode.class);

            employee = mapper.convertValue(response.get("data"), Employee.class);
        } catch (EmployeeNotFoundException e) {
            throw new EmployeeNotFoundException("No employees found.");
        } catch (Exception e) {
            throw new ExternalClientException(e.getMessage());
        }

        return employee;
    }

    @Override
    public Employee createEmployee(Employee employee) throws ExternalClientException {

        RepoEmployeeDTO employeeDTO = this.convertToRepoEmployeeDTO(employee);

        Employee newEmployee;

        try {
            log.info("Creating new employee from external API: {}", employeeDTO);
            JsonNode response = restClient.post()
                    .uri("/employee")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(employeeDTO)
                    .retrieve()
                    .body(JsonNode.class);

            newEmployee = mapper.convertValue(response.get("data"), Employee.class);
        }catch (Exception e) {
            throw new ExternalClientException(e.getMessage());
        }

        return newEmployee;
    }

    @Override
    public Boolean deleteEmployeeById(String id) throws ExternalClientException{

        Employee employee = this.findById(id);
        Boolean deleted;

        try {
            log.info("Deleting employee by id from external API: {}", id);
            JsonNode response = restClient.delete()
                    .uri("/employee/{name}", employee.getEmployeeName())
                    .retrieve()
                    .body(JsonNode.class);

            deleted = mapper.convertValue(response, Boolean.class);
        } catch (Exception e) {
            throw new ExternalClientException(e.getMessage());
        }

        return deleted;
    }

    public RepoEmployeeDTO convertToRepoEmployeeDTO(Employee employee) {
        RepoEmployeeDTO dto = new RepoEmployeeDTO();
        dto.setName(employee.getEmployeeName());
        dto.setSalary(employee.getEmployeeSalary());
        dto.setAge(employee.getEmployeeAge());
        dto.setTitle(employee.getEmployeeTitle());
        return dto;
    }
}
