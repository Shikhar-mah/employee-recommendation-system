package com.backend.employee_recommendation.controller;


import com.backend.employee_recommendation.module.Employee;
import com.backend.employee_recommendation.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/add-employee")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee){
        return ResponseEntity.ok(employeeService.addEmployee(employee));
    }

//    @PostMapping("/add-many-employee")
//    public ResponseEntity<List<Employee>> addManyEmployees(@RequestBody List<Employee> employeeList){
//        return ResponseEntity.ok(employeeService.addManyEmployees(employeeList));
//    }

    @GetMapping("/all-employees")
    public ResponseEntity<List<Employee>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/by-skills")
    public ResponseEntity<List<Employee>> getEmployeeBySkills(@RequestParam List<String> skills){
        return ResponseEntity.ok(employeeService.searchEmployee(skills));
    }





}
