package com.backend.employee_recommendation.repository;

import com.backend.employee_recommendation.model.ProjectRequiredSkills;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProjectRequiredSkillsRepository extends JpaRepository<ProjectRequiredSkills, UUID> {

    List<ProjectRequiredSkills> findByProjectId(UUID projectId);


}
