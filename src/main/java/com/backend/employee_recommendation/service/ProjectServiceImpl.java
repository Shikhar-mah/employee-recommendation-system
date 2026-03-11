package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.model.Project;
import com.backend.employee_recommendation.model.ProjectRequiredSkills;
import com.backend.employee_recommendation.model.Skill;
import com.backend.employee_recommendation.repository.ProjectRepository;
import com.backend.employee_recommendation.repository.ProjectRequiredSkillsRepository;
import com.backend.employee_recommendation.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProjectServiceImpl implements ProjectService{

    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    SkillRepository skillRepository;

    @Autowired
    ProjectRequiredSkillsRepository projectRequiredSkillsRepository;


    @Override
    public Project addProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public List<Project> fetchAllProject(Project project) {
        return (List<Project>) projectRepository.findAll();
    }

    @Override
    public Project updateProject(Project project, UUID projectId) {

        Project project_to_update = projectRepository.findById(projectId).get();

        project_to_update.setName(project.getName());
        project_to_update.setRequiredSkills(updatedSkillForTheProject(project.getRequiredSkills(), project_to_update.getRequiredSkills()));

        return project_to_update;
    }

    @Override
    public void deleteProject(UUID projectId) {
        projectRepository.deleteById(projectId);
    }

    @Override
    public ProjectRequiredSkills projectSkillAssignment(UUID projectId, String skillName) {

        //Initializing the return object
        ProjectRequiredSkills projectRequiredSkills = new ProjectRequiredSkills();

        //Fetching the data required
        Project project = projectRepository.findById(projectId).get();
        Skill skill = skillRepository.findBySkillName(skillName).get();

        //Setting the values for skill required for the project
        projectRequiredSkills.setProject(project);
        projectRequiredSkills.setSkill(skill);

        return projectRequiredSkillsRepository.save(projectRequiredSkills);
    }


    // Operations apart from CRUD and business logic

    // Adding new skills to the old skills list
    private List<ProjectRequiredSkills> updatedSkillForTheProject(List<ProjectRequiredSkills> newSkillsToAdd, List<ProjectRequiredSkills> oldSkills) {
        List<ProjectRequiredSkills> updatedSkills = new ArrayList<>(oldSkills);
        updatedSkills.addAll(newSkillsToAdd);
        return updatedSkills;
    }
}
