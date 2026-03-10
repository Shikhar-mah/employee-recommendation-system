package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.module.Employee;
import com.backend.employee_recommendation.module.Skill;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    SkillRepository skillRepository;

    @Override
    public Employee addEmployee(Employee employee) {
        Set<Skill> managedSkills = new HashSet<>();
        for(Skill skill : employee.getSkills()){
            Skill existingSkill = skillRepository
                    .findByName(skill.getName())
                    .orElseGet(() -> skillRepository.save(skill));
            managedSkills.add(existingSkill);
        }
        employee.setSkills(managedSkills);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> allEmployees = employeeRepository.findAll();

        return allEmployees;
    }

    @Override
    public List<Employee> searchEmployee(List<String> skills) {
        return employeeRepository.findEmployeesBySkills(skills);
    }

    @Override
    public void deleteEmployee(Long id) {

    }
}
