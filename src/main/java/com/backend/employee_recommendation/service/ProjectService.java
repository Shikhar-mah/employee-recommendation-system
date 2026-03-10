package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.module.Employee;
import com.backend.employee_recommendation.module.Project;
import com.backend.employee_recommendation.module.SkillsRequired;

import java.util.List;

public interface ProjectService {

    Project addProject(Project project);
    List<Employee> capableEmployeeForProjectAndAvailability(List<String> requiredSkills);


}
