package com.hospitalstaff.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospitalstaff.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
}