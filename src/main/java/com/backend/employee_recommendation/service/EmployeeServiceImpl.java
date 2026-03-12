package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.EmployeeSkill;
import com.backend.employee_recommendation.model.Skill;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.EmployeeSkillRepository;
import com.backend.employee_recommendation.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    SkillRepository skillRepository;

    @Autowired
    EmployeeSkillRepository employeeSkillRepository;

    //Adding a new employee
    @Override
    public Employee addEmployee(EmployeeDTO dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDesignation(dto.getDesignation());
        employee.setExperience(dto.getExperience());
//        employee_to_save.setSkills(getListOfEmployeeSkills(dto.getSkills(), employee_to_save));

        //adding skills to employee
        List<EmployeeSkill> employeeSkills = new ArrayList<>();
        for(String skillName: dto.getSkills()){
            Skill skill = skillRepository.findBySkillName(skillName)
                    .orElseGet(() -> {
                        Skill newSkill = new Skill(skillName);
                        return skillRepository.save(newSkill);
                    });

            EmployeeSkill es = new EmployeeSkill();
            es.setEmployee(employee);
            es.setSkill(skill);
            employeeSkills.add(es);
        }

        employee.setSkills(employeeSkills);
        return employeeRepository.save(employee);
    }

    //Fetching the entire list of employee
    @Override
    public List<Employee> fetchEmployeeList() {
        return (List<Employee>) employeeRepository.findAll();
    }

    // Updating the existing employee details
    @Override
    public Employee updateEmployee(EmployeeDTO dto, UUID employeeId) {

        //1. Fetch the employee by id
        Employee employee_to_update = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

        //2. Update the fields
        employee_to_update.setName(dto.getName());
        employee_to_update.setEmail(dto.getEmail());
        employee_to_update.setDesignation(dto.getDesignation());
        employee_to_update.setExperience(dto.getExperience());

        //3. Get Current skills for fast lookup
        Set<String> currentSkillNames = employee_to_update.getSkills().stream()
                .map(es -> es.getSkill().getSkillName().toLowerCase())
                .collect(Collectors.toSet());

        //4. Add new skills from DTO that were not present earlier
        for(String skillName: dto.getSkills()) {
            String normalized = skillName.toLowerCase();
            if (!(currentSkillNames.contains(normalized))) {
                Skill skill = skillRepository.findBySkillName(skillName)
                        .orElseGet(() -> {
                            Skill newSkill = new Skill(skillName);
                            return skillRepository.save(newSkill);
                        });

                // Create the association
                EmployeeSkill es = new EmployeeSkill();
                es.setEmployee(employee_to_update);
                es.setSkill(skill);
                employee_to_update.getSkills().add(es);
            }
        }
        //5. Save
        return employeeRepository.save(employee_to_update);
    }

    @Override
    public void deleteEmployee(UUID employeeId) {
        employeeRepository.deleteById(employeeId);
    }

    @Override
    public EmployeeSkill employeeSkillAssignment(UUID employeeId, String skillName) {

        //fetching employee and skills by ids
        Employee employee = employeeRepository.findById(employeeId).get();
        Skill skill = skillRepository.findBySkillName(skillName).get();

        //creating a new object employee skill object
        EmployeeSkill employeeSkill = new EmployeeSkill();

        //Setting the values for employee skills
        employeeSkill.setEmployee(employee);
        employeeSkill.setSkill(skill);

        return employeeSkillRepository.save(employeeSkill);
    }


    // Operations apart from CRUD and business logic

    // Adding new skills to the old skills list
    private List<EmployeeSkill> updatedSkills(Employee employee, List<EmployeeSkill> newSkills, List<EmployeeSkill> oldSkills) {

        for(EmployeeSkill skill: newSkills){
            employeeSkillRepository.save(skill);
        }

        List<EmployeeSkill> updatedList = new ArrayList<>(oldSkills);
        updatedList.addAll(newSkills);

        return updatedList;
    }


    List<EmployeeSkill> getListOfEmployeeSkills(List<String> skills, Employee employee){

        //created a list of skills
        List<Skill> list_of_skills = new ArrayList<>();
        for(String skillName:skills){
            list_of_skills.add(new Skill(skillName));
        }

        //create a list of Employee Skills
        List<EmployeeSkill> list_of_emp_skills = new ArrayList<>();








        return null;
    }




}
