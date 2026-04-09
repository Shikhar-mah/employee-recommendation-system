package com.backend.employee_recommendation.controller;


import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    //further improvements, display only employee dto
    @PostMapping("/add-employee")
    public ResponseEntity<Employee> addEmployee(@Valid @RequestBody EmployeeDTO employee){
        return ResponseEntity.ok(employeeService.addEmployee(employee));
    }

    @GetMapping("/all-employees")
    public ResponseEntity<List<Employee>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.fetchEmployeeList());
    }

    @PutMapping("/update-employee/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable UUID id, @Valid @RequestBody EmployeeDTO employee){
        return ResponseEntity.ok(employeeService.updateEmployee(employee, id));
    }

    @DeleteMapping("/employee-delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable UUID id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().body("Employee Successfully deleted.");
    }

    @GetMapping("/me")
    public ResponseEntity<EmployeeDTO> getMyDetails(
            @RequestHeader("Authorization") String authorizationHeader
            ){
        return ResponseEntity.ok(employeeService.fetchMyDetails(authorizationHeader));
    }


}
