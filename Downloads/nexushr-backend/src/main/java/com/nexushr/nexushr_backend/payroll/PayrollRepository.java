package com.nexushr.nexushr_backend.payroll;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findByEmployeeId(Long employeeId);

    List<Payroll> findByMonth(String month);

    List<Payroll> findByYear(Integer year);

    List<Payroll> findByPaymentStatus(String paymentStatus);

}