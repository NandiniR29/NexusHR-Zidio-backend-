package com.nexushr.nexushr_backend.payroll;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payroll")
@CrossOrigin(origins = "*")
public class PayrollController {

    @Autowired
    private PayrollService payrollService;

    @PostMapping
    public PayrollResponseDTO generatePayroll(
            @RequestBody PayrollRequestDTO requestDTO) {

        return payrollService.generatePayroll(requestDTO);
    }

    @GetMapping
    public List<PayrollResponseDTO> getAllPayrolls() {

        return payrollService.getAllPayrolls();
    }

    @GetMapping("/{id}")
    public PayrollResponseDTO getPayrollById(
            @PathVariable Long id) {

        return payrollService.getPayrollById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<PayrollResponseDTO> getPayrollByEmployee(
            @PathVariable Long employeeId) {

        return payrollService.getPayrollByEmployee(employeeId);
    }

    @PutMapping("/{id}")
    public PayrollResponseDTO updatePayroll(
            @PathVariable Long id,
            @RequestBody PayrollRequestDTO requestDTO) {

        return payrollService.updatePayroll(id, requestDTO);
    }

    @DeleteMapping("/{id}")
    public String deletePayroll(
            @PathVariable Long id) {

        payrollService.deletePayroll(id);

        return "Payroll deleted successfully.";
    }
}