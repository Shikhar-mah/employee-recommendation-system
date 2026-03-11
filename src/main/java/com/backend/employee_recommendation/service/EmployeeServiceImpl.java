package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.EmployeeSkill;
import com.backend.employee_recommendation.model.Skill;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.EmployeeSkillRepository;
import com.backend.employee_recommendation.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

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
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    //Fetching the entire list of employee
    @Override
    public List<Employee> fetchEmployeeList(Employee employee) {
        return (List<Employee>) employeeRepository.findAll();
    }

    // Updating the existing employee details
    @Override
    public Employee updateEmployee(Employee employee, UUID employeeId) {
        //Initializing a new employee data class
        Employee employee_to_update = employeeRepository.findById(employeeId).get();

        employee_to_update.setEmail(employee.getEmail());
        employee_to_update.setDesignation(employee.getDesignation());
        employee_to_update.setExperience(employee.getExperience());
        employee_to_update.setSkills(updatedSkills(employee_to_update, employee.getSkills(), employee_to_update.getSkills()));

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
}
