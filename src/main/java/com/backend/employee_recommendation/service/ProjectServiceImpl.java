package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.ProjectDTO;
import com.backend.employee_recommendation.dto.RequiredSkillDTO;
import com.backend.employee_recommendation.model.Project;
import com.backend.employee_recommendation.model.ProjectRequiredSkills;
import com.backend.employee_recommendation.model.Skill;
import com.backend.employee_recommendation.repository.ProjectRepository;
import com.backend.employee_recommendation.repository.ProjectRequiredSkillsRepository;
import com.backend.employee_recommendation.repository.SkillRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImpl implements ProjectService{

    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    SkillRepository skillRepository;

    @Autowired
    ProjectRequiredSkillsRepository projectRequiredSkillsRepository;


    @Override
    @Transactional
    public Project addProject(ProjectDTO dto) {
        Project project = new Project();
        project.setProjectId(dto.getProjectId());
        project.setName(dto.getName());
        project.setVendorName(dto.getVendorName());
        project.setVendorEmail(dto.getEmail());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setPriority(dto.getPriority());

        List<ProjectRequiredSkills> requiredSkills = new ArrayList<>();
        for (RequiredSkillDTO rs : dto.getRequiredSkills()) {
            Skill skill = skillRepository.findBySkillName(rs.getSkillName())
                    .orElseGet(() -> skillRepository.save(new Skill(rs.getSkillName())));

            ProjectRequiredSkills prs = new ProjectRequiredSkills();
            prs.setProject(project);
            prs.setSkill(skill);
            prs.setRequiredProficiency(rs.getRequiredProficiency());   // enum
            requiredSkills.add(prs);
        }
        project.setRequiredSkills(requiredSkills);
        return projectRepository.save(project);
    }

    @Override
    public List<Project> fetchAllProject() {
        return (List<Project>) projectRepository.findAll();
    }

    @Override
    @Transactional
    public Project updateProject(ProjectDTO dto, UUID projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

        project.setProjectId(dto.getProjectId());
        project.setName(dto.getName());
        project.setVendorName(dto.getVendorName());
        project.setVendorEmail(dto.getEmail());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setPriority(dto.getPriority());

        // Build map of existing required skills
        Map<String, ProjectRequiredSkills> existingSkillMap = project.getRequiredSkills().stream()
                .collect(Collectors.toMap(
                        prs -> prs.getSkill().getSkillName().toLowerCase(),
                        prs -> prs
                ));

        Set<String> processedSkillNames = new HashSet<>();
        List<ProjectRequiredSkills> updatedSkills = new ArrayList<>();

        for (RequiredSkillDTO rs : dto.getRequiredSkills()) {
            String skillName = rs.getSkillName();
            String key = skillName.toLowerCase();
            processedSkillNames.add(key);

            Skill skill = skillRepository.findBySkillName(skillName)
                    .orElseGet(() -> skillRepository.save(new Skill(skillName)));

            ProjectRequiredSkills existing = existingSkillMap.get(key);
            if (existing != null) {
                existing.setRequiredProficiency(rs.getRequiredProficiency());
                updatedSkills.add(existing);
            } else {
                ProjectRequiredSkills prs = new ProjectRequiredSkills();
                prs.setProject(project);
                prs.setSkill(skill);
                prs.setRequiredProficiency(rs.getRequiredProficiency());
                updatedSkills.add(prs);
            }
        }

        // Remove skills no longer present
        project.getRequiredSkills().removeIf(prs -> !processedSkillNames.contains(
                prs.getSkill().getSkillName().toLowerCase()));

        project.getRequiredSkills().addAll(updatedSkills);

        return projectRepository.save(project);
    }

    @Override
    public void deleteProject(UUID projectId) {
        projectRepository.deleteById(projectId);
    }




    // Operations apart from CRUD and business logic

    // Adding new skills to the old skills list
    private List<ProjectRequiredSkills> updatedSkillForTheProject(List<ProjectRequiredSkills> newSkillsToAdd, List<ProjectRequiredSkills> oldSkills) {
        List<ProjectRequiredSkills> updatedSkills = new ArrayList<>(oldSkills);
        updatedSkills.addAll(newSkillsToAdd);
        return updatedSkills;
    }

    /*
    Not needed right now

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
     */


}
