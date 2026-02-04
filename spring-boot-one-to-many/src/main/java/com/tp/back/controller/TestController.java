package com.tp.back.controller;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tp.back.entity.Department;
import com.tp.back.entity.Employee;
import com.tp.back.repository.DepartmentRepository;

@RestController
public class TestController {

    @Autowired
    private DepartmentRepository departmentRepository;

    @GetMapping("/save")
    public String saveData() {

        Department dept = new Department();
        dept.setDeptName("IT");

        Employee e1 = new Employee();
        e1.setName("Tanmoy");
        e1.setDepartment(dept);

        Employee e2 = new Employee();
        e2.setName("Rahul");
        e2.setDepartment(dept);

        dept.setEmployees(Arrays.asList(e1, e2));

        departmentRepository.save(dept);

        return "One-To-Many Data Saved";
    }
}
