package com.employee.EmpoyeeJPA.repository;

import com.employee.EmpoyeeJPA.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
