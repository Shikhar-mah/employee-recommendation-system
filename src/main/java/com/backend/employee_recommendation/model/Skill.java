package com.backend.employee_recommendation.model;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "skill")
@Data
public class Skill implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "skill_name", unique = true)
    String skillName;

    public Skill(){}

    public Skill(String skillName){
        this.skillName = skillName;
    }


}
