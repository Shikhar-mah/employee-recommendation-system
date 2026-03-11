package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.EmployeeScore;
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
    public void recommendationAlgorithm(UUID projectId) {

        //fetch project using project id
        Project project = projectRepository.findById(projectId).get();

        //fetch the list of all the required skills for the given project id
        List<ProjectRequiredSkills> requiredSkillsList = projectRequiredSkillsRepository.findByProjectId(projectId);

        //fetch the list of all employees
        List<Employee> allEmployees = employeeRepository.findAll();

        //for each employee get the score
        List<EmployeeScore> scoredEmployees = new ArrayList<>();
        for (Employee employee: allEmployees){
            int score = get_score(employee, requiredSkillsList);
            scoredEmployees.add(new EmployeeScore(employee, score));
        }

        scoredEmployees.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
    }

    @Override
    public SortedMap<Integer, Employee> rankedEmployees() {
        return null;
    }


    //Functions to help above operations

    // calculating the score for each employee
    int get_score(Employee employee, List<ProjectRequiredSkills> skills_required_for_project){

        //initialize the score
        int score = 0;

        //fetch the list of skills for each employee
        List<EmployeeSkill> employeeSkills = employee.getSkills();

        // using streams to convert skills required from ProjectRequiredSkills to
        // set in order to reduce the time complexity
        // 1. firstly it streams the data
        // 2. Maps each skill to a specific skill name
        // 3. using the Collectors to convert into a set
        Set<String> projectSkillSet = skills_required_for_project.stream()
                .map(skill -> skill.getSkill().getSkillName().toLowerCase())
                .collect(Collectors.toSet());

        //calculate skill match
        int skillCount = 0;
        int skillScore = 0;
        for(EmployeeSkill employeeSkill: employeeSkills){

            if(skill_is_present(employeeSkill.getSkill().getSkillName(), projectSkillSet)){
                skillCount++;
            }
        }
        skillScore = (skillCount*1);

        //calculate experience score
        int expScore = (employee.getExperience())*1;

        //calculate designation score
        int designationPoints = 0;
        switch (employee.getDesignation().toLowerCase()) {

            case "intern":
                designationPoints = 1;
                break;

            case "junior developer":
                designationPoints = 2;
                break;

            case "software developer":
                designationPoints = 3;
                break;

            case "senior developer":
                designationPoints = 4;
                break;

            case "tech lead":
                designationPoints = 5;
                break;

            case "engineering manager":
                designationPoints = 6;
                break;

            default:
                designationPoints = 0;
        }

        //computing final score
        score = skillScore + expScore + designationPoints;

        return score;
    }

    // if the employee has the skill that is required for the project
    boolean skill_is_present(String skill_to_check, Set<String> projectSkillSet){
        return projectSkillSet.contains(skill_to_check.toLowerCase());
    }
}
