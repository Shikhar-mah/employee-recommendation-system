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

    @PostMapping("/add-employee")
    public ResponseEntity<Employee> addEmployee(@Valid @RequestBody EmployeeDTO employee){
        return ResponseEntity.ok(employeeService.addEmployee(employee));
    }
//
    @GetMapping("/all-employees")
    public ResponseEntity<List<Employee>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.fetchEmployeeList());
    }

    @PutMapping("/employee/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable UUID empId, @Valid @RequestBody EmployeeDTO employee){
        return ResponseEntity.ok(employeeService.updateEmployee(employee, empId));
    }


//
//    @GetMapping("/by-skills")
//    public ResponseEntity<List<Employee>> getEmployeeBySkills(@RequestParam List<String> skills){
//        return ResponseEntity.ok(employeeService.searchEmployee(skills));
//    }





}
