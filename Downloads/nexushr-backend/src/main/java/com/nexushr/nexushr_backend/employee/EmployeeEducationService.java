package com.nexushr.nexushr_backend.employee;

import java.util.List;

public interface EmployeeEducationService {

    EmployeeEducation addEducation(EmployeeEducation education);

    EmployeeEducation updateEducation(Long id, EmployeeEducation education);

    EmployeeEducation getEducationById(Long id);

    List<EmployeeEducation> getEducationByEmployee(Long employeeId);

    List<EmployeeEducation> getAllEducation();

    void deleteEducation(Long id);

}