package com.hospitalstaff.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospitalstaff.entity.Staff;

public interface StaffRepository extends JpaRepository<Staff, Long> {
}