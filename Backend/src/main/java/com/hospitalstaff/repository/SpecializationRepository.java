package com.hospitalstaff.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospitalstaff.entity.Specialization;
import java.util.List;

public interface SpecializationRepository extends JpaRepository<Specialization, Long> {

    List<Specialization> findByRoleId(Long roleId);
}