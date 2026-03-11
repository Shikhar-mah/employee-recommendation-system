package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.EmployeeSkill;

import java.util.List;
import java.util.UUID;

//@Service
public interface EmployeeService {
    Employee addEmployee(EmployeeDTO employee);
    List<Employee> fetchEmployeeList(Employee employee);
    Employee updateEmployee(Employee employee, UUID employeeId);
    void deleteEmployee(UUID employeeId);
    EmployeeSkill employeeSkillAssignment(UUID employeeId, String skillName);
}
