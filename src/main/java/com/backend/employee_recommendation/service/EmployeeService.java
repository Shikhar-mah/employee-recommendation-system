package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.model.Employee;

import java.util.List;

//@Service
public interface EmployeeService {
    Employee addEmployee(Employee employee);
    List<Employee> getAllEmployees();
    List<Employee> searchEmployee(List<String> skills);
    void deleteEmployee(Long id);
    void employeeScore(List<Employee> allEmployees);

}
