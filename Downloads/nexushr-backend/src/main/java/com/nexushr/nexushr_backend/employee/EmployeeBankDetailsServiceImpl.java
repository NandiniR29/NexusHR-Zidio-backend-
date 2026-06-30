package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeBankDetailsServiceImpl implements EmployeeBankDetailsService {

    @Autowired
    private EmployeeBankDetailsRepository employeeBankDetailsRepository;

    @Override
    public EmployeeBankDetails addBankDetails(EmployeeBankDetails bankDetails) {
        return employeeBankDetailsRepository.save(bankDetails);
    }

    @Override
    public EmployeeBankDetails updateBankDetails(Long id, EmployeeBankDetails bankDetails) {

        EmployeeBankDetails existing = employeeBankDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bank Details not found"));

        existing.setEmployee(bankDetails.getEmployee());
        existing.setBankName(bankDetails.getBankName());
        existing.setAccountNumber(bankDetails.getAccountNumber());
        existing.setIfscCode(bankDetails.getIfscCode());
        existing.setBranch(bankDetails.getBranch());
        existing.setAccountHolderName(bankDetails.getAccountHolderName());
        existing.setAccountType(bankDetails.getAccountType());
        existing.setUpiId(bankDetails.getUpiId());
        existing.setSalaryAccount(bankDetails.getSalaryAccount());

        return employeeBankDetailsRepository.save(existing);
    }

    @Override
    public EmployeeBankDetails getBankDetailsById(Long id) {

        return employeeBankDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bank Details not found"));
    }

    @Override
    public List<EmployeeBankDetails> getBankDetailsByEmployee(Long employeeId) {

        return employeeBankDetailsRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<EmployeeBankDetails> getAllBankDetails() {

        return employeeBankDetailsRepository.findAll();
    }

    @Override
    public void deleteBankDetails(Long id) {

        EmployeeBankDetails bankDetails = employeeBankDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bank Details not found"));

        employeeBankDetailsRepository.delete(bankDetails);
    }
}