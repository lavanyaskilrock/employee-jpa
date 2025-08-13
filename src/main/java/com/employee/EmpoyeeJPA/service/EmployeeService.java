package com.employee.EmpoyeeJPA.service;

import com.employee.EmpoyeeJPA.entity.Employee;
import com.employee.EmpoyeeJPA.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void addEmployee(Employee employee) {
      if (employee.getSkills() != null) {
            employee.getSkills().forEach(skill -> skill.setEmployee(employee));
        }
        employeeRepository.save(employee);
    }

    public void addEmployees(List<Employee> employees) {
        for (Employee emp : employees) {
            if (emp.getSkills() != null) {
                emp.getSkills().forEach(skill -> skill.setEmployee(emp));
            }
     }
        employeeRepository.saveAll(employees);
    }

    public Employee getEmployeeById(int id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }


    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}
