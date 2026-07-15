package com.example.Emp_leave_management.controller;

import com.example.Emp_leave_management.entity.Employee;
import com.example.Emp_leave_management.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmpController {

      @Autowired
      private EmpService service;

      @PostMapping
      public Employee saveEmp(@RequestBody Employee emp){
          return service.saveEmp(emp);
      }

      @GetMapping
      public List<Employee> getAllEmp(){
          return service.getAllEmp();
      }

      @GetMapping("/{id}")
      public Employee getEmpById(@PathVariable long id){
          return service.getEmpById(id);
      }

      @PutMapping("/{id}")
      public Employee updateEmp(@PathVariable Long id , @RequestBody Employee emp){
          return service.updateEmp(id , emp);
      }

      @DeleteMapping("/{id}")
      public void deleteEmpById(@PathVariable Long id){
          service.deleteById(id);
      }
}
