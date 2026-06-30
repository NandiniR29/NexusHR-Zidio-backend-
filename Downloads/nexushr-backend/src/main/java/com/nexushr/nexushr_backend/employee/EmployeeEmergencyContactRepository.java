package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeEmergencyContactRepository extends JpaRepository<EmployeeEmergencyContact, Long> {

    List<EmployeeEmergencyContact> findByEmployeeId(Long employeeId);

}