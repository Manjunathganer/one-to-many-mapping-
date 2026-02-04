package com.tp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tp.back.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
