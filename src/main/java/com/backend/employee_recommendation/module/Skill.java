package com.backend.employee_recommendation.module;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "skill")
@Data
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(unique = true)
    String name;

//    @ManyToMany(mappedBy = "skills")
//    Set<Employee> employees = new HashSet<>();
}
