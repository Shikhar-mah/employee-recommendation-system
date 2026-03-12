package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.ProjectDTO;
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
import java.util.Set;
import java.util.UUID;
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
    public Project addProject(ProjectDTO dto) {

        //1. Initialize new Project
        Project newProject = new Project();

        //2. Add simple details
        newProject.setName(dto.getName());
        newProject.setVendorName(dto.getVendorName());
        newProject.setVendorEmail(dto.getEmail());

        //3. Adding skills required for project
        List<ProjectRequiredSkills> projectRequiredSkills = new ArrayList<>();
        for(String skillName: dto.getRequiredSkills()){

            Skill skill = skillRepository.findBySkillName(skillName)
                    .orElseGet(() -> {
                        Skill newSkill = new Skill(skillName);
                        return skillRepository.save(newSkill);
                    });

            ProjectRequiredSkills prs = new ProjectRequiredSkills();
            prs.setProject(newProject);
            prs.setSkill(skill);
            projectRequiredSkills.add(prs);
        }

        //4. Adding project required skill to new project
        newProject.setRequiredSkills(projectRequiredSkills);

        //5. saving the new project
        return projectRepository.save(newProject);
    }

    @Override
    public List<Project> fetchAllProject() {
        return (List<Project>) projectRepository.findAll();
    }

    @Override
    public Project updateProject(ProjectDTO dto, UUID projectId) {

        //1. Fetch the project require for update
        Project project_to_update = projectRepository.findById(projectId)
                        .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

        //2. update simple details
        project_to_update.setName(dto.getName());
        project_to_update.setVendorName(dto.getVendorName());
        project_to_update.setVendorEmail(dto.getEmail());

        //3. Get current skills required for the project
        Set<String> currentSkillNames = project_to_update.getRequiredSkills().stream()
                .map(prs -> prs.getSkill().getSkillName())
                .collect(Collectors.toSet());

        //4. Add new skills required from DTO
        for(String skillName: dto.getRequiredSkills()){
            String normalized = skillName.toLowerCase();
            if(!(currentSkillNames.contains(normalized))){
                Skill skill = skillRepository.findBySkillName(skillName)
                        .orElseGet(() -> {
                            Skill newSkill = new Skill(skillName);
                            return skillRepository.save(newSkill);
                        });

                ProjectRequiredSkills prs = new ProjectRequiredSkills();
                prs.setProject(project_to_update);
                prs.setSkill(skill);
                project_to_update.getRequiredSkills().add(prs);
            }
        }

        //5. save
        return projectRepository.save(project_to_update);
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
