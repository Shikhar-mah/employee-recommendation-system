package com.backend.employee_recommendation.repository;

import com.backend.employee_recommendation.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
