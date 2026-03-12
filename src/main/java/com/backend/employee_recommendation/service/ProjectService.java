package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.ProjectDTO;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.Project;
import com.backend.employee_recommendation.model.ProjectRequiredSkills;

import java.util.List;
import java.util.UUID;

public interface ProjectService {

    Project addProject(ProjectDTO project);
    List<Project> fetchAllProject();
    Project updateProject(ProjectDTO project, UUID projectId);
    void deleteProject(UUID projectId);

//    ProjectRequiredSkills projectSkillAssignment(UUID projectId, String skillName);
}
