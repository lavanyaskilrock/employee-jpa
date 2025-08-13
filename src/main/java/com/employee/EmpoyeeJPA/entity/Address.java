package com.employee.EmpoyeeJPA.entity;
import javax.persistence.*;
@Entity
@Table(name="addresses")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String street;
    private String city;
    private String pincode;

}
