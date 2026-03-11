package com.backend.employee_recommendation.controller;

import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.Project;
import com.backend.employee_recommendation.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectController {

//    @Autowired
//    ProjectService projectService;
//
//    @PostMapping("/add-new-project")
//    public ResponseEntity<Project> addProject(Project project){
//        return ResponseEntity.ok(projectService.addProject(project));
//    }
//
//    @GetMapping("/available-employee")
//    public ResponseEntity<List<Employee>> listOfAvailableEmployees(List<String> skills){
//        return ResponseEntity.ok(projectService.capableEmployeeForProjectAndAvailability(skills));
//    }

}
