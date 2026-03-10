package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.module.Employee;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

//@Service
public interface EmployeeService {
    Employee addEmployee(Employee employee);
    List<Employee> addManyEmployees(List<Employee> employeeList);
    List<Employee> getAllEmployees();
//    HashSet<Employee> searchEmployee(List<String> skills);
    Employee getEmployee(Long id);
    void deleteEmployee(Long id);
}
