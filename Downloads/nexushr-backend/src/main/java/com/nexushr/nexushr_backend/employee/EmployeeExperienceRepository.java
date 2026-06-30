package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeExperienceRepository extends JpaRepository<EmployeeExperience, Long> {

    List<EmployeeExperience> findByEmployeeId(Long employeeId);

}