package com.nexushr.nexushr_backend.employee;

import java.util.List;

public interface EmployeeBankDetailsService {

    EmployeeBankDetails addBankDetails(EmployeeBankDetails bankDetails);

    EmployeeBankDetails updateBankDetails(Long id, EmployeeBankDetails bankDetails);

    EmployeeBankDetails getBankDetailsById(Long id);

    List<EmployeeBankDetails> getBankDetailsByEmployee(Long employeeId);

    List<EmployeeBankDetails> getAllBankDetails();

    void deleteBankDetails(Long id);

}