package com.employee.EmpoyeeJPA.repository;

import com.employee.EmpoyeeJPA.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Integer> {
    List<Skill> findBySkillName(String skillName);

    List<Skill> findByEmployee_Id(Integer employeeId);
}
