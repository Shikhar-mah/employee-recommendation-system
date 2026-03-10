package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.module.Employee;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public Employee addEmployee(Employee employee) {
        employeeRepository.save(employee);
        return employee;
    }

    @Override
    public List<Employee> addManyEmployees(List<Employee> employeeList) {
        for(Employee employee: employeeList){
            employeeRepository.save(employee);
        }
        return employeeList;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> allEmployees = employeeRepository.findAll();

        return allEmployees;
    }

//    @Override
//    public HashSet<Employee> searchEmployee(List<String> skills) {
//
//        HashSet<Employee> employeesFetched = null;
//
//        for(String skill : skills){
//            List<Employee> employeeWithParticularSkill = employeeRepository.findBySkills(skill);
//            for(Employee employee: employeeWithParticularSkill){
//                employeesFetched.add(employee);
//            }
//        }
//
//        return employeesFetched;
//    }

    @Override
    public Employee getEmployee(Long id) {
        return null;
    }

    @Override
    public void deleteEmployee(Long id) {

    }
}
