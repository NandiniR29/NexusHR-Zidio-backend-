package com.nexushr.nexushr_backend.payroll;

import java.util.List;

public interface PayrollService {

    PayrollResponseDTO generatePayroll(PayrollRequestDTO requestDTO);

    PayrollResponseDTO updatePayroll(Long id, PayrollRequestDTO requestDTO);

    PayrollResponseDTO getPayrollById(Long id);

    List<PayrollResponseDTO> getAllPayrolls();

    List<PayrollResponseDTO> getPayrollByEmployee(Long employeeId);

    void deletePayroll(Long id);

}