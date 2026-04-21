package com.backend.employee_recommendation.controller;


import com.backend.employee_recommendation.config.SecurityConfig;
import com.backend.employee_recommendation.dto.EmployeeCacheDTO;
import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.service.AuthenticationService;
import com.backend.employee_recommendation.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @Autowired
    private AuthenticationService authenticationService;

    //further improvements, display only employee dto
    @PostMapping("/add-employee")
    public ResponseEntity<Employee> addEmployee(
            @Valid @RequestBody EmployeeDTO employee,
            @RequestHeader("Authorization") String authenticationHeader
    ){
        return ResponseEntity.ok(employeeService.addEmployee(employee));
    }

    @GetMapping("/all-employees")
    public ResponseEntity<List<EmployeeCacheDTO>> getAllEmployees(){
        System.out.println("👍Fetch All employees");
        return ResponseEntity.ok(employeeService.fetchEmployeeList());
    }

    @PutMapping("/update-employee/{email}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable String email,
            @RequestHeader("Authorization") String authorizationHeader,
            @Valid @RequestBody EmployeeDTO employee
    ){
        return ResponseEntity.ok(employeeService.updateEmployee(email, employee));
    }

    @DeleteMapping("/employee-delete/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable UUID id,
            @RequestHeader("Authorization") String authorizationHeader
    ){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().body("Employee Successfully deleted.");
    }

    @GetMapping("/me")
    public ResponseEntity<EmployeeCacheDTO> getMyDetails(){
        System.out.println("😎Access self data");
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(employeeService.fetchMyDetails(email));
    }


}
