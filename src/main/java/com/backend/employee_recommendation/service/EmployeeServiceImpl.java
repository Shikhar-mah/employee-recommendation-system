package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.dto.SkillProficiency;
import com.backend.employee_recommendation.exceptions.EmployeeNotAuthorizedException;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.EmployeeSkill;
import com.backend.employee_recommendation.model.Skill;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.EmployeeSkillRepository;
import com.backend.employee_recommendation.repository.SkillRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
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

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    //Adding a new employee
    @Override
    @Transactional
    public Employee addEmployee(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setEmpId(dto.getEmpId());
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPassword(passwordEncoder.encode(dto.getPassword()));
        employee.setDesignation(dto.getDesignation());
        employee.setExperience(dto.getExperience());
        employee.setAvailable(dto.isAvailable());

        List<EmployeeSkill> employeeSkills = new ArrayList<>();
        for (SkillProficiency sp : dto.getSkills()) {
            Skill skill = skillRepository.findBySkillName(sp.getSkillName())
                    .orElseGet(() -> skillRepository.save(new Skill(sp.getSkillName())));

            EmployeeSkill es = new EmployeeSkill();
            es.setEmployee(employee);
            es.setSkill(skill);
            es.setProficiency(sp.getProficiency());   // enum: BEGINNER/INTERMEDIATE/ADVANCED
            employeeSkills.add(es);
        }
        employee.setSkills(employeeSkills);
        return employeeRepository.save(employee);
        //return dto format
    }

    //Fetching the entire list of employee
    //further improvements (display through dto)
    @Override
    public List<Employee> fetchEmployeeList() {
        return (List<Employee>) employeeRepository.findAll();
    }

    // Updating the existing employee details
    @Override
    @Transactional
//    public Employee updateEmployee(EmployeeDTO dto, String email) {
//        Employee employee = employeeRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + email));
//
//        // Update simple fields
//        if (Objects.nonNull(dto.getEmail()) && !"".equalsIgnoreCase(dto.getEmail())){
//            employee.setEmail(dto.getEmail());
//        }
//
//        if (Objects.nonNull(dto.getDesignation()) && !"".equalsIgnoreCase(dto.getDesignation())){
//            employee.setDesignation(dto.getDesignation());
//        }
//
//        if (Objects.nonNull(dto.getExperience())){
//            employee.setExperience(dto.getExperience());
//        }
//
//        if (Objects.nonNull(dto.getEmail())){
//            employee.setAvailable(dto.isAvailable());
//        }
//
//
//        if(Objects.nonNull(dto.getSkills())){
//            // Build map of existing skills for quick lookup
//            Map<String, EmployeeSkill> existingSkillMap = employee.getSkills().stream()
//                    .collect(Collectors.toMap(
//                            es -> es.getSkill().getSkillName().toLowerCase(),
//                            es -> es
//                    ));
//
//            Set<String> processedSkillNames = new HashSet<>();
//            List<EmployeeSkill> updatedSkills = new ArrayList<>();
//
//            for (SkillProficiency sp : dto.getSkills()) {
//                String skillName = sp.getSkillName();
//                String key = skillName.toLowerCase();
//                processedSkillNames.add(key);
//
//                Skill skill = skillRepository.findBySkillName(skillName)
//                        .orElseGet(() -> skillRepository.save(new Skill(skillName)));
//
//                EmployeeSkill existing = existingSkillMap.get(key);
//                if (existing != null) {
//                    // Update proficiency of existing skill
//                    existing.setProficiency(sp.getProficiency());
//                    updatedSkills.add(existing);
//                } else {
//                    // Create new association
//                    EmployeeSkill es = new EmployeeSkill();
//                    es.setEmployee(employee);
//                    es.setSkill(skill);
//                    es.setProficiency(sp.getProficiency());
//                    updatedSkills.add(es);
//                }
//            }
//
//            // Add/update the processed skills (avoid duplicates)
//            employee.getSkills().addAll(updatedSkills);
//        }
//
//        return employeeRepository.save(employee);
//    }

    public Employee updateEmployee(String email, EmployeeDTO dto, String authHeader) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String jwt_email = auth.getName();


        if(!Objects.equals(email, jwt_email)){
            throw new EmployeeNotAuthorizedException("You are not authorized to update this entry!");
        }


        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + email));

        // Update simple fields
        if (Objects.nonNull(dto.getEmail()) && !"".equalsIgnoreCase(dto.getEmail())){
            employee.setEmail(dto.getEmail());
        }

        if (Objects.nonNull(dto.getDesignation()) && !"".equalsIgnoreCase(dto.getDesignation())){
            employee.setDesignation(dto.getDesignation());
        }

        if (Objects.nonNull(dto.getExperience())){
            employee.setExperience(dto.getExperience());
        }

        if (Objects.nonNull(dto.getEmail())){
            employee.setAvailable(dto.isAvailable());
        }


        if(Objects.nonNull(dto.getSkills())) {
            // Build map of existing skills for quick lookup
            Map<String, EmployeeSkill> existingSkillMap = employee.getSkills().stream()
                    .collect(Collectors.toMap(
                            es -> es.getSkill().getSkillName().toLowerCase(),
                            es -> es
                    ));

            Set<String> processedSkillNames = new HashSet<>();
            List<EmployeeSkill> updatedSkills = new ArrayList<>();

            for (SkillProficiency sp : dto.getSkills()) {
                String skillName = sp.getSkillName();
                String key = skillName.toLowerCase();
                processedSkillNames.add(key);

                Skill skill = skillRepository.findBySkillName(skillName)
                        .orElseGet(() -> skillRepository.save(new Skill(skillName)));

                EmployeeSkill existing = existingSkillMap.get(key);
                if (existing != null) {
                    // Update proficiency of existing skill
                    existing.setProficiency(sp.getProficiency());
                    updatedSkills.add(existing);
                } else {
                    // Create new association
                    EmployeeSkill es = new EmployeeSkill();
                    es.setEmployee(employee);
                    es.setSkill(skill);
                    es.setProficiency(sp.getProficiency());
                    updatedSkills.add(es);
                }
            }

            // Add/update the processed skills (avoid duplicates)
            employee.getSkills().addAll(updatedSkills);
        }

        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(UUID employeeId) {
        employeeRepository.deleteById(employeeId);
    }

    @Override
    public EmployeeDTO fetchMyDetails(String authorizationHeader) {
//        String authHeader = authorizationHeader.getHeader("Authorization");
        String jwt = authorizationHeader.substring(7);
        String email = jwtService.extractUsername(jwt);

        Employee employee = employeeRepository.findByEmail(email).get();

        EmployeeDTO myDetails = new EmployeeDTO();
        myDetails.setName(employee.getName());
        myDetails.setEmpId(employee.getEmpId());
        myDetails.setAvailable(employee.isAvailable());
        myDetails.setEmail(email);
        myDetails.setSkills(
                employee.getSkills()
                        .stream()
                        .map(es -> {
                            SkillProficiency sk = new SkillProficiency(
                                    es.getSkill().getSkillName(),
                                    es.getProficiency()
                            );
                            return sk;
                        })
                        .collect(Collectors.toList())
        );
        myDetails.setExperience(employee.getExperience());
        myDetails.setDesignation(employee.getDesignation());

        return myDetails;
    }

    //****************** ADDITIONAL FUNCTION REQUIREMENTS ************//
    //FOR ABOVE OPERATIONS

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

    //*********************************************************************//


    /*
    ****************** ADDITIONAL FUNCTIONALITIES ******************
    Adding one skill in case needed. Not much use in this project for now.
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
     */



}
