package com.nexushr.nexushr_backend.employee;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeResponseDTO addEmployee(EmployeeRequestDTO requestDTO) {

        Employee employee = new Employee();

        employee.setEmployeeCode(requestDTO.getEmployeeCode());
        employee.setFirstName(requestDTO.getFirstName());
        employee.setMiddleName(requestDTO.getMiddleName());
        employee.setLastName(requestDTO.getLastName());
        employee.setEmail(requestDTO.getEmail());
        employee.setPhoneNumber(requestDTO.getPhoneNumber());
        employee.setAlternatePhone(requestDTO.getAlternatePhone());
        employee.setDateOfBirth(requestDTO.getDateOfBirth());
        employee.setGender(requestDTO.getGender());
        employee.setBloodGroup(requestDTO.getBloodGroup());
        employee.setMaritalStatus(requestDTO.getMaritalStatus());
        employee.setNationality(requestDTO.getNationality());
        employee.setAadhaarNumber(requestDTO.getAadhaarNumber());
        employee.setPanNumber(requestDTO.getPanNumber());
        employee.setPassportNumber(requestDTO.getPassportNumber());
        employee.setAddress(requestDTO.getAddress());
        employee.setCity(requestDTO.getCity());
        employee.setState(requestDTO.getState());
        employee.setCountry(requestDTO.getCountry());
        employee.setPinCode(requestDTO.getPinCode());
        employee.setDepartment(requestDTO.getDepartment());
        employee.setDesignation(requestDTO.getDesignation());
        employee.setReportingManager(requestDTO.getReportingManager());
        employee.setEmploymentType(requestDTO.getEmploymentType());
        employee.setSalary(requestDTO.getSalary());
        employee.setHireDate(requestDTO.getHireDate());
        employee.setJoiningDate(requestDTO.getJoiningDate());
        employee.setRelievingDate(requestDTO.getRelievingDate());
        employee.setEmployeeStatus(requestDTO.getEmployeeStatus());
        employee.setEmergencyContactName(requestDTO.getEmergencyContactName());
        employee.setEmergencyContactNumber(requestDTO.getEmergencyContactNumber());
        employee.setEmergencyContactRelation(requestDTO.getEmergencyContactRelation());
        employee.setUsername(requestDTO.getUsername());
        employee.setPassword(requestDTO.getPassword());

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToDTO(savedEmployee);
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(id).orElseThrow();

        employee.setFirstName(requestDTO.getFirstName());
        employee.setLastName(requestDTO.getLastName());
        employee.setEmail(requestDTO.getEmail());
        employee.setPhoneNumber(requestDTO.getPhoneNumber());
        employee.setDepartment(requestDTO.getDepartment());
        employee.setDesignation(requestDTO.getDesignation());
        employee.setSalary(requestDTO.getSalary());

        Employee updatedEmployee = employeeRepository.save(employee);

        return convertToDTO(updatedEmployee);
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id).orElseThrow();

        return convertToDTO(employee);
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        List<EmployeeResponseDTO> response = new ArrayList<>();

        for (Employee employee : employees) {
            response.add(convertToDTO(employee));
        }

        return response;
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public EmployeeResponseDTO getEmployeeByCode(String employeeCode) {

        Employee employee = employeeRepository.findByEmployeeCode(employeeCode).orElseThrow();

        return convertToDTO(employee);
    }

    @Override
    public EmployeeResponseDTO getEmployeeByEmail(String email) {

        Employee employee = employeeRepository.findByEmail(email).orElseThrow();

        return convertToDTO(employee);
    }

    private EmployeeResponseDTO convertToDTO(Employee employee) {

        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setId(employee.getId());
        dto.setEmployeeCode(employee.getEmployeeCode());
        dto.setFirstName(employee.getFirstName());
        dto.setMiddleName(employee.getMiddleName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setPhoneNumber(employee.getPhoneNumber());
        dto.setDepartment(employee.getDepartment());
        dto.setDesignation(employee.getDesignation());
        dto.setSalary(employee.getSalary());
        dto.setJoiningDate(employee.getJoiningDate());
        dto.setEmployeeStatus(employee.getEmployeeStatus());
        dto.setActive(employee.getActive());

        return dto;
    }
}