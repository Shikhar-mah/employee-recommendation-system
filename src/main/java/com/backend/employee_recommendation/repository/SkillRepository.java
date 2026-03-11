package com.backend.employee_recommendation.repository;

import com.backend.employee_recommendation.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SkillRepository extends JpaRepository<Skill, UUID> {

//    Optional<Skill> findByName(String name);
    Optional<Skill> findBySkillName(String skillName);

}
