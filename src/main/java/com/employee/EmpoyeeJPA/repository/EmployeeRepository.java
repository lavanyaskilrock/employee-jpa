package com.employee.EmpoyeeJPA.repository;

import com.employee.EmpoyeeJPA.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByDepartment_Id(Integer departmentId);
    List<Employee> findBySkills_Id(Integer skillId);
}
