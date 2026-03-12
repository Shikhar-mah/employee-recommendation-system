package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.RecommendationResultDTO;
import com.backend.employee_recommendation.model.*;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.ProjectRepository;
import com.backend.employee_recommendation.repository.ProjectRequiredSkillsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    ProjectRequiredSkillsRepository projectRequiredSkillsRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public List<RecommendationResultDTO> recommendationAlgorithm(UUID projectId) {

        //1. fetch project using project id
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

        //2. fetch the list of all the required skills for the given project id
        List<ProjectRequiredSkills> requiredSkillsList = projectRequiredSkillsRepository.findByProjectId(projectId);

        // use set for faster operations
        Set<String> requiredSkillNames = requiredSkillsList.stream()
                .map(prs -> prs.getSkill().getSkillName().toLowerCase())
                .collect(Collectors.toSet());

        //3. fetch the list of all employees
        List<Employee> allEmployees = employeeRepository.findAll();
        List<RecommendationResultDTO> results = new ArrayList<>();

        //for each employee get the score
        for (Employee employee: allEmployees){
            // Get employee's skill names
            List<String> employeeSkillNames = employee.getSkills().stream()
                    .map(es -> es.getSkill().getSkillName())
                    .collect(Collectors.toList());

            // Find matched skills
            List<String> matchedSkills = employeeSkillNames.stream()
                    .filter(skill -> requiredSkillNames.contains(skill.toLowerCase()))
                    .collect(Collectors.toList());

            int skillCount = matchedSkills.size();
            int expScore = employee.getExperience();
            int designationScore = getDesignationPoints(employee.getDesignation());
            int totalScore = skillCount + expScore + designationScore;


            //Build DTO
            RecommendationResultDTO dto = new RecommendationResultDTO();
            dto.setEmployeeId(employee.getId());
            dto.setEmployeeName(employee.getName());
            dto.setScore(totalScore);
            dto.setMatchedSkills(matchedSkills);
            dto.setExplanation(skillCount + " matching skills, " + expScore + " years experience, " + employee.getDesignation());
            results.add(dto);

        }
        results.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
        return results;
    }

    //Get the score for the designation
    private int getDesignationPoints(String designation) {
        if (designation == null) return 0;
        switch (designation.toLowerCase()) {
            case "intern":               return 1;
            case "junior developer":      return 2;
            case "software developer":    return 3;
            case "senior developer":      return 4;
            case "tech lead":             return 5;
            case "engineering manager":   return 6;
            default:                      return 0;
        }
    }
}
