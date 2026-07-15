package com.example.Emp_leave_management.service;

import com.example.Emp_leave_management.entity.Employee;
import com.example.Emp_leave_management.repo.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {

    @Autowired
    private EmpRepo repo;

    // 1. Function to save an employee
    public Employee saveEmp(Employee emp){
        System.out.println(emp);
        return repo.save(emp);
    }

    // 2. Function to get all employees
    public List<Employee> getAllEmp(){
        return repo.findAll();
    }

    // 3. Function to get employee by Id
    public Employee getEmpById(long id){
        return repo.findById(id).orElse(null);
    }

    // 4. Update employee
    public Employee updateEmp(Long id , Employee emp){
        Employee existing =  repo.findById(id).orElseThrow();

        existing.setFirstName(emp.getFirstName());
        existing.setLastName(emp.getLastName());
        existing.setEmail(emp.getEmail());
        existing.setDesignation(emp.getDesignation());
        existing.setDepartment(emp.getDepartment());
        existing.setSalary(emp.getSalary());

        return repo.save(existing);
    }

    // 5. Delete emp by ID
    public void deleteById(Long id){
        repo.deleteById(id);
    }

    public static class CustomUserDetailsService {
    }
}
