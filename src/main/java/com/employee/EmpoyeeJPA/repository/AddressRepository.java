package com.employee.EmpoyeeJPA.repository;

import com.employee.EmpoyeeJPA.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Integer> {
}
