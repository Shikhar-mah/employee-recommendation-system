package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.EmployeeSkill;
import com.backend.employee_recommendation.repository.EmployeeSkillRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
public class EmployeeDTO {

//    private UUID id;
//    private UUID empId;
    private String name;
    private String email;
    private String designation;
    private int experience;
    private List<String> skills;
//
//    @Autowired
//    private EmployeeSkillRepository employeeSkillRepository;
//
//
//    private void setSkills(EmployeeSkill employeeSkill){
//
//        //initializing the list
//        List<String> skills = new ArrayList<>();
//
//        //Adding skills to the list
//        List<EmployeeSkill> skills_of_employee = employeeSkillRepository.findByEmployeeId(empId);
//        for(EmployeeSkill skill:skills_of_employee){
//            String skillName = skill.getSkill().getSkillName();
//            skills.add(skillName);
//        }
//
//        this.skills = skills;
//    }

}
