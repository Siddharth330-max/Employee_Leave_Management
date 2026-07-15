package com.example.Emp_leave_management.repo;

import com.example.Emp_leave_management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpRepo extends JpaRepository<Employee , Long> {
}
