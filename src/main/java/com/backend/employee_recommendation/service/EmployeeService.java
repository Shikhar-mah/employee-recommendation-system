package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.EmployeeCacheDTO;
import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.exceptions.EmployeeNotAuthorizedException;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.EmployeeSkill;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;
import java.util.UUID;

//@Service
public interface EmployeeService {
    Employee addEmployee(EmployeeDTO employee);
    List<EmployeeCacheDTO> fetchEmployeeList();
    Employee updateEmployee(String email, EmployeeDTO employee) throws EmployeeNotAuthorizedException;
    void deleteEmployee(UUID employeeId);

    EmployeeCacheDTO fetchMyDetails(String email);

    EmployeeCacheDTO getEmployeeByEmailForCache(String email);

    Employee loadUserByEmail(String email);

    /* Functions not needed for now

    EmployeeSkill employeeSkillAssignment(UUID employeeId, String skillName);

     */
}
