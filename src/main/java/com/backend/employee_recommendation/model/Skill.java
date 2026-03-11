package com.backend.employee_recommendation.model;

import jakarta.persistence.*;
import lombok.Data;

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
