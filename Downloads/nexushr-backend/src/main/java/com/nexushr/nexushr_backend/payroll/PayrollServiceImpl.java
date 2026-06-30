package com.nexushr.nexushr_backend.payroll;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nexushr.nexushr_backend.employee.Employee;
import com.nexushr.nexushr_backend.employee.EmployeeRepository;

@Service
public class PayrollServiceImpl implements PayrollService {

    @Autowired
    private PayrollRepository payrollRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public PayrollResponseDTO generatePayroll(PayrollRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(requestDTO.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Payroll payroll = new Payroll();

        payroll.setEmployee(employee);
        payroll.setMonth(requestDTO.getMonth());
        payroll.setYear(requestDTO.getYear());

        payroll.setBasicSalary(requestDTO.getBasicSalary());
        payroll.setHra(requestDTO.getHra());
        payroll.setDa(requestDTO.getDa());
        payroll.setBonus(requestDTO.getBonus());
        payroll.setOvertime(requestDTO.getOvertime());
        payroll.setDeductions(requestDTO.getDeductions());
        payroll.setPf(requestDTO.getPf());
        payroll.setTax(requestDTO.getTax());

        double gross = requestDTO.getBasicSalary()
                + requestDTO.getHra()
                + requestDTO.getDa()
                + requestDTO.getBonus()
                + requestDTO.getOvertime();

        double net = gross
                - requestDTO.getDeductions()
                - requestDTO.getPf()
                - requestDTO.getTax();

        payroll.setGrossSalary(gross);
        payroll.setNetSalary(net);

        payroll.setPaymentDate(requestDTO.getPaymentDate());
        payroll.setPaymentMode(requestDTO.getPaymentMode());
        payroll.setPaymentStatus("PAID");

        Payroll saved = payrollRepository.save(payroll);

        return mapToDTO(saved);
    }

    @Override
    public PayrollResponseDTO updatePayroll(Long id, PayrollRequestDTO requestDTO) {

        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));

        payroll.setMonth(requestDTO.getMonth());
        payroll.setYear(requestDTO.getYear());

        payroll.setBasicSalary(requestDTO.getBasicSalary());
        payroll.setHra(requestDTO.getHra());
        payroll.setDa(requestDTO.getDa());
        payroll.setBonus(requestDTO.getBonus());
        payroll.setOvertime(requestDTO.getOvertime());
        payroll.setDeductions(requestDTO.getDeductions());
        payroll.setPf(requestDTO.getPf());
        payroll.setTax(requestDTO.getTax());

        double gross = requestDTO.getBasicSalary()
                + requestDTO.getHra()
                + requestDTO.getDa()
                + requestDTO.getBonus()
                + requestDTO.getOvertime();

        double net = gross
                - requestDTO.getDeductions()
                - requestDTO.getPf()
                - requestDTO.getTax();

        payroll.setGrossSalary(gross);
        payroll.setNetSalary(net);

        payroll.setPaymentDate(requestDTO.getPaymentDate());
        payroll.setPaymentMode(requestDTO.getPaymentMode());

        return mapToDTO(payrollRepository.save(payroll));
    }

    @Override
    public PayrollResponseDTO getPayrollById(Long id) {

        return mapToDTO(payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found")));
    }

    @Override
    public List<PayrollResponseDTO> getAllPayrolls() {

        return payrollRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PayrollResponseDTO> getPayrollByEmployee(Long employeeId) {

        return payrollRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deletePayroll(Long id) {

        payrollRepository.deleteById(id);

    }

    private PayrollResponseDTO mapToDTO(Payroll payroll) {

        PayrollResponseDTO dto = new PayrollResponseDTO();

        dto.setId(payroll.getId());
        dto.setEmployeeId(payroll.getEmployee().getId());
        dto.setEmployeeCode(payroll.getEmployee().getEmployeeCode());
        dto.setEmployeeName(
                payroll.getEmployee().getFirstName() + " " +
                payroll.getEmployee().getLastName());

        dto.setMonth(payroll.getMonth());
        dto.setYear(payroll.getYear());

        dto.setBasicSalary(payroll.getBasicSalary());
        dto.setHra(payroll.getHra());
        dto.setDa(payroll.getDa());
        dto.setBonus(payroll.getBonus());
        dto.setOvertime(payroll.getOvertime());
        dto.setDeductions(payroll.getDeductions());
        dto.setPf(payroll.getPf());
        dto.setTax(payroll.getTax());

        dto.setGrossSalary(payroll.getGrossSalary());
        dto.setNetSalary(payroll.getNetSalary());

        dto.setPaymentDate(payroll.getPaymentDate());
        dto.setPaymentMode(payroll.getPaymentMode());
        dto.setPaymentStatus(payroll.getPaymentStatus());

        return dto;
    }
}