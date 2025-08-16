package com.employee.EmpoyeeJPA.controller;

import com.employee.EmpoyeeJPA.entity.Employee;
import com.employee.EmpoyeeJPA.entity.Skill;
import com.employee.EmpoyeeJPA.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/employee")
    public String createEmployee(@RequestBody Employee emp) {
        employeeService.addEmployee(emp);
        return "Employee Added";
    }

    @PostMapping("/employees")
    public String createEmployees(@RequestBody List<Employee> employeeList) {
        employeeService.addEmployees(employeeList);
        return "Employees Added";
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable("id") int id) {
        return employeeService.getEmployeeById(id);
    }
    @GetMapping("/employees")
    public Page<Employee> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));

        return employeeService.getAllEmployees(pageable);
    }
    @GetMapping("/departments/{departmentId}/employees")
    public List<Employee> getEmployeesByDepartmentId(@PathVariable Integer departmentId) {
        return employeeService.getEmployeesByDepartmentId(departmentId);
    }
    @GetMapping("/skills/{skillId}/employees")
    public List<Employee> getEmployeesBySkillId(@PathVariable Integer skillId) {
        return employeeService.getEmployeesBySameSkill(skillId);
    }


    @PostMapping("/skills")
    public Skill addSkill(@RequestBody Skill skill) {
        return employeeService.addSkill(skill);
    }


}

