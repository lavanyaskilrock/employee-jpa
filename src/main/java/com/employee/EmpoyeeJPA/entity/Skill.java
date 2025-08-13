package com.employee.EmpoyeeJPA.entity;

import javax.persistence.*;

@Entity
@Table (name="skills")
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String skillName;
}
