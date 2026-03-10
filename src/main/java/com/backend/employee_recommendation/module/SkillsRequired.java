package com.backend.employee_recommendation.module;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "skills_required_for_project")
@Data
public class SkillsRequired {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(unique = true)
    String name;

}
