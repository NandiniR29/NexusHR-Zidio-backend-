package com.nexushr.nexushr_backend.employee;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDTO addEmployee(EmployeeRequestDTO requestDTO);

    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO);

    EmployeeResponseDTO getEmployeeById(Long id);

    List<EmployeeResponseDTO> getAllEmployees();

    void deleteEmployee(Long id);

    EmployeeResponseDTO getEmployeeByCode(String employeeCode);

    EmployeeResponseDTO getEmployeeByEmail(String email);

}