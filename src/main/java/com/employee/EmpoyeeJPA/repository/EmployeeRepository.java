package com.employee.EmpoyeeJPA.repository;

import com.employee.EmpoyeeJPA.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByDepartment_Id(Integer departmentId);
    @Query("SELECT e FROM Employee e JOIN e.skills s " +
            "WHERE s.skillName = (" +
            "   SELECT s2.skillName FROM Skill s2 WHERE s2.id = :skillId" +
            ")")
    List<Employee> findEmployeesBySameSkill(@Param("skillId") Integer skillId);
}

