package com.hospitalstaff.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospitalstaff.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}