package com.employee.EmpoyeeJPA.entity;
import javax.persistence.*;
import java.util.List;
@Entity
@Table(name="employees")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String name;
    @OneToMany
    private Address address;
    @ManyToOne
    private Department department;
    @OneToMany
    private List<Skill> skills;
}
