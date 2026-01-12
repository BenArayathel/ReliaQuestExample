package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class Employee {


   private String id;
   @JsonProperty("employee_name")
   private String employeeName;
   @JsonProperty("employee_salary")
   private Integer employeeSalary;
   @JsonProperty("employee_age")
   private Integer employeeAge;
   @JsonProperty("employee_title")
   private String employeeTitle;
   @JsonProperty("employee_email")
   private String employeeEmail;

    public Employee() {}

    public Employee(String id, String employeeName, Integer employeeSalary, Integer employeeAge, String employeeTitle, String employeeEmail) {
        this.id = id;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
        this.employeeAge = employeeAge;
        this.employeeTitle = employeeTitle;
        this.employeeEmail = employeeEmail;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Integer getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(Integer employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public Integer getEmployeeAge() {
        return employeeAge;
    }

    public void setEmployeeAge(Integer employeeAge) {
        this.employeeAge = employeeAge;
    }

    public String getEmployeeTitle() {
        return employeeTitle;
    }

    public void setEmployeeTitle(String employeeTitle) {
        this.employeeTitle = employeeTitle;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public void setEmployeeEmail(String employeeEmail) {
        this.employeeEmail = employeeEmail;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", employeeName='" + employeeName + '\'' +
                ", employeeSalary=" + employeeSalary +
                ", employeeAge=" + employeeAge +
                ", employeeTitle='" + employeeTitle + '\'' +
                ", employeeEmail='" + employeeEmail + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(employeeName, employee.employeeName) && Objects.equals(employeeSalary, employee.employeeSalary) && Objects.equals(employeeAge, employee.employeeAge) && Objects.equals(employeeTitle, employee.employeeTitle) && Objects.equals(employeeEmail, employee.employeeEmail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, employeeName, employeeSalary, employeeAge, employeeTitle, employeeEmail);
    }
}
