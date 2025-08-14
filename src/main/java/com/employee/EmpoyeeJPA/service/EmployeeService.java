package com.employee.EmpoyeeJPA.service;
import com.employee.EmpoyeeJPA.entity.Address;
import com.employee.EmpoyeeJPA.entity.Employee;
import com.employee.EmpoyeeJPA.entity.Skill;
import com.employee.EmpoyeeJPA.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void addEmployee(Employee employee) {
        if (employee.getAddresses() != null) {
            for (Address address : employee.getAddresses()) {
                address.setEmployee(employee);
            }
        }
        if (employee.getSkills() != null) {
            for (Skill skill : employee.getSkills()) {
                skill.setEmployee(employee);
            }
        }

        employeeRepository.save(employee);
    }

    public void addEmployees(List<Employee> employees) {
        for (Employee employee : employees) {
            if (employee.getAddresses() != null) {
                for (Address address : employee.getAddresses()) {
                    address.setEmployee(employee);
                }
            }

            if (employee.getSkills() != null) {
                for (Skill skill : employee.getSkills()) {
                    skill.setEmployee(employee);
                }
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
}
