package com.employee.EmpoyeeJPA.entity;
import javax.persistence.*;
import java.util.ArrayList;
@Entity
@Table(name="departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String deptHead;
    private ArrayList<Employee> employees;
}
