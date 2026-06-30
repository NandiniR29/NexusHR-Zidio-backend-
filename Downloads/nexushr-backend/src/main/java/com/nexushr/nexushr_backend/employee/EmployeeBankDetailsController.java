package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bank-details")
@CrossOrigin(origins = "*")
public class EmployeeBankDetailsController {

    @Autowired
    private EmployeeBankDetailsService employeeBankDetailsService;

    @PostMapping
    public EmployeeBankDetails addBankDetails(@RequestBody EmployeeBankDetails bankDetails) {

        return employeeBankDetailsService.addBankDetails(bankDetails);
    }

    @GetMapping
    public List<EmployeeBankDetails> getAllBankDetails() {

        return employeeBankDetailsService.getAllBankDetails();
    }

    @GetMapping("/{id}")
    public EmployeeBankDetails getBankDetailsById(@PathVariable Long id) {

        return employeeBankDetailsService.getBankDetailsById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeBankDetails> getBankDetailsByEmployee(@PathVariable Long employeeId) {

        return employeeBankDetailsService.getBankDetailsByEmployee(employeeId);
    }

    @PutMapping("/{id}")
    public EmployeeBankDetails updateBankDetails(
            @PathVariable Long id,
            @RequestBody EmployeeBankDetails bankDetails) {

        return employeeBankDetailsService.updateBankDetails(id, bankDetails);
    }

    @DeleteMapping("/{id}")
    public String deleteBankDetails(@PathVariable Long id) {

        employeeBankDetailsService.deleteBankDetails(id);

        return "Bank Details deleted successfully.";
    }
}