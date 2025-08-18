package com.employee.EmpoyeeJPA.service;

import com.employee.EmpoyeeJPA.entity.Address;
import com.employee.EmpoyeeJPA.entity.Department;
import com.employee.EmpoyeeJPA.entity.Employee;
import com.employee.EmpoyeeJPA.entity.Skill;
import com.employee.EmpoyeeJPA.exception.EmployeeNotFoundException;
import com.employee.EmpoyeeJPA.exception.SkillNotFoundException;
import com.employee.EmpoyeeJPA.repository.AddressRepository;
import com.employee.EmpoyeeJPA.repository.DepartmentRepository;
import com.employee.EmpoyeeJPA.repository.EmployeeRepository;
import com.employee.EmpoyeeJPA.repository.SkillRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final SkillRepository skillRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository,
                           SkillRepository skillRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.skillRepository = skillRepository;
    }

    public void addEmployee(Employee employee) {
        if (employee.getDepartment() != null) {
            Department dept = employee.getDepartment();

            if (dept.getId() != null) {
                Department existingDept = departmentRepository.findDepartmentById(dept.getId());
                if (existingDept != null) {
                    employee.setDepartment(existingDept);
                } else {
                    Department savedDept = departmentRepository.save(dept);
                    employee.setDepartment(savedDept);
                }
            } else {
                Department existingDept = departmentRepository.findByName(dept.getName());
                if (existingDept != null) {
                    employee.setDepartment(existingDept);
                } else {
                    Department savedDept = departmentRepository.save(dept);
                    employee.setDepartment(savedDept);
                }
            }
        }

        if (employee.getSkills() != null) {
            for (Skill skill : employee.getSkills()) {
                skill.setEmployee(employee);
            }
        }

        if (employee.getAddresses() != null) {
            for (Address address : employee.getAddresses()) {
                address.setEmployee(employee);
            }
        }

        employeeRepository.save(employee);
    }

    public void addEmployees(List<Employee> employees) {
        for (Employee employee : employees) {

            if (employee.getDepartment() != null) {
                Department dept = employee.getDepartment();

                if (dept.getId() != null) {
                    Department existingDept = departmentRepository.findDepartmentById(dept.getId());
                    if (existingDept != null) {
                        employee.setDepartment(existingDept);
                    } else {
                        Department savedDept = departmentRepository.save(dept);
                        employee.setDepartment(savedDept);
                    }
                } else {
                    Department existingDept = departmentRepository.findByName(dept.getName());
                    if (existingDept != null) {
                        employee.setDepartment(existingDept);
                    } else {
                        Department savedDept = departmentRepository.save(dept);
                        employee.setDepartment(savedDept);
                    }
                }
            }

            if (employee.getSkills() != null) {
                for (Skill skill : employee.getSkills()) {
                    skill.setEmployee(employee);
                }
            }

            if (employee.getAddresses() != null) {
                for (Address address : employee.getAddresses()) {
                    address.setEmployee(employee);
                }
            }
        }

        employeeRepository.saveAll(employees);
    }

    public Employee getEmployeeBySkillId(Integer id) throws SkillNotFoundException {
        Skill skill = skillRepository.findById(id).orElse(null);
        if(skill!=null){
            return skill.getEmployee();
        }
        else{
            throw new SkillNotFoundException("Skill not found");
        }
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesByDepartmentId(Integer departmentId) {
        return employeeRepository.findByDepartment_Id(departmentId);
    }
    public List<Employee> getEmployeesBySameSkill(Integer skillId) {
        return employeeRepository.findEmployeesBySameSkill(skillId);
    }



    public Employee getEmployeeById(Integer id) throws EmployeeNotFoundException {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

    }

    public List<Skill> getSkillByName(String skillName) {
        return skillRepository.findBySkillName(skillName);
    }


    public Skill addSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    public Page<Employee> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }
}