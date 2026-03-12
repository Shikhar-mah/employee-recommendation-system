package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.RecommendationResultDTO;
import com.backend.employee_recommendation.model.*;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.ProjectRepository;
import com.backend.employee_recommendation.repository.ProjectRequiredSkillsRepository;
import jakarta.transaction.Transactional;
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
    @Transactional
    public List<RecommendationResultDTO> recommendationAlgorithm(UUID projectId) {
        // 1. Fetch project and its required skills
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

        List<ProjectRequiredSkills> requiredSkillsList = project.getRequiredSkills(); // already loaded
        int numberOfRequiredSkills = requiredSkillsList.size();

        // 2. Get project priority and compute its weight
        Priority priority = project.getPriority();
        double priorityWeight = getPriorityWeight(priority);

        // 3. Build a map: skillName (lowercase) -> required proficiency level
        Map<String, ProficiencyLevel> requiredSkillMap = requiredSkillsList.stream()
                .collect(Collectors.toMap(
                        prs -> prs.getSkill().getSkillName().toLowerCase(),
                        ProjectRequiredSkills::getRequiredProficiency
                ));

        // 4. Fetch all employees (both available and unavailable; availability gives bonus)
        List<Employee> allEmployees = employeeRepository.findAll();

        List<RecommendationResultDTO> results = new ArrayList<>();

        // 5. Compute raw and normalized score for each employee
        for (Employee employee : allEmployees) {
            // Employee's skills map: skillName (lowercase) -> proficiency level
            Map<String, ProficiencyLevel> employeeSkillMap = employee.getSkills().stream()
                    .collect(Collectors.toMap(
                            es -> es.getSkill().getSkillName().toLowerCase(),
                            EmployeeSkill::getProficiency
                    ));

            // --- Skill match raw score (weighted by priority) ---
            double skillRaw = 0.0;
            List<String> matchedSkills = new ArrayList<>();

            for (Map.Entry<String, ProficiencyLevel> reqEntry : requiredSkillMap.entrySet()) {
                String skillName = reqEntry.getKey();
                ProficiencyLevel requiredLevel = reqEntry.getValue(); // not directly used in raw, but we use employee's level

                ProficiencyLevel employeeLevel = employeeSkillMap.get(skillName);
                if (employeeLevel != null) {
                    // Employee has the skill → add points based on his proficiency level
                    int profValue = proficiencyToValue(employeeLevel);
                    skillRaw += profValue * priorityWeight;
                    matchedSkills.add(skillName); // store matched skill (lowercase, but could be original)
                }
            }

            // --- Availability raw score (max 10) ---
            double availabilityRaw = employee.isAvailable() ? 10.0 : 0.0;

            // --- Experience raw score (capped at 15) ---
            double experienceRaw = Math.min(employee.getExperience(), 15);

            // --- Designation raw score (max 6) ---
            double designationRaw = designationToValue(employee.getDesignation());

            // Total raw score
            double totalRaw = skillRaw + availabilityRaw + experienceRaw + designationRaw;

            // --- Maximum possible raw score for this project ---
            double maxSkillRaw = 3.0 * numberOfRequiredSkills * priorityWeight; // 3 = max proficiency value
            double maxTotalRaw = maxSkillRaw + 10.0 + 15.0 + 6.0; // 10+15+6 = 31

            // Normalize to 100
            int normalizedScore = (int) Math.round((totalRaw / maxTotalRaw) * 100.0);

            // Build DTO
            RecommendationResultDTO dto = new RecommendationResultDTO();
            dto.setEmployeeId(employee.getEmpId());
            dto.setEmployeeName(employee.getName());
            dto.setScore(normalizedScore);
            dto.setMatchedSkills(matchedSkills);
            dto.setExplanation(String.format(
                    "Skill points: %.1f, %s, %d years experience, %s",
                    skillRaw,
                    employee.isAvailable() ? "Available" : "Not available",
                    employee.getExperience(),
                    employee.getDesignation()
            ));
            if(!(dto.getMatchedSkills().isEmpty())){
                results.add(dto);
            }
        }

        // 6. Sort descending by score
        results.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));

        // 7. Assign ranks
        int rank = 1;
        for (RecommendationResultDTO dto : results) {
            dto.setRank(rank++);
        }

        return results;
    }

    // Helper: convert ProficiencyLevel to numeric value
    private int proficiencyToValue(ProficiencyLevel level) {
        if (level == null) return 0;
        switch (level) {
            case BEGINNER:      return 1;
            case INTERMEDIATE:  return 2;   // note: typo in enum, but keeping as is
            case ADVANCED:      return 3;
            default:            return 0;
        }
    }

    // Helper: convert designation to numeric value (max 6)
    private int designationToValue(String designation) {
        if (designation == null) return 0;
        switch (designation.toLowerCase()) {
            case "intern":                return 1;
            case "junior developer":       return 2;
            case "software developer":     return 3;
            case "senior developer":       return 4;
            case "tech lead":              return 5;
            case "engineering manager":    return 6;
            default:                       return 0;
        }
    }

    // Helper: get priority weight
    private double getPriorityWeight(Priority priority) {
        if (priority == null) return 1.0;
        switch (priority) {
            case LOW:    return 0.8;
            case MEDIUM: return 1.0;
            case HIGH:   return 1.2;
            default:     return 1.0;
        }
    }
}
