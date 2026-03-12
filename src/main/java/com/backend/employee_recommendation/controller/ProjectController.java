package com.backend.employee_recommendation.controller;

import com.backend.employee_recommendation.dto.ProjectDTO;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.Project;
import com.backend.employee_recommendation.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/project")
public class ProjectController {

    @Autowired
    ProjectService projectService;

    //upgrade - display through an dto class
    @PostMapping("/add-project")
    public ResponseEntity<Project> addProject(@RequestBody ProjectDTO project){
        return ResponseEntity.ok(projectService.addProject(project));
    }

    @GetMapping("/all-projects")
    public ResponseEntity<List<Project>> fetchAllProjects(){
        return ResponseEntity.ok(projectService.fetchAllProject());
    }

    @PutMapping("/update-project/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable UUID id, @Valid @RequestBody ProjectDTO project){
        return ResponseEntity.ok(projectService.updateProject(project, id));
    }

    @DeleteMapping("/delete-project/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable UUID id){
        projectService.deleteProject(id);
        return ResponseEntity.ok().body("Project Successfully deleted.");
    }


//    @GetMapping("/available-employee")
//    public ResponseEntity<List<Employee>> listOfAvailableEmployees(List<String> skills){
//        return ResponseEntity.ok(projectService.capableEmployeeForProjectAndAvailability(skills));
//    }

}
