package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeBankDetailsRepository extends JpaRepository<EmployeeBankDetails, Long> {

    List<EmployeeBankDetails> findByEmployeeId(Long employeeId);

}