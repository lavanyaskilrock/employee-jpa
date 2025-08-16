package com.employee.EmpoyeeJPA.repository;

import com.employee.EmpoyeeJPA.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    Department findByName(String name);
    Department findDepartmentById(Integer id);
}
