package com.nexushr.nexushr_backend.employee;

import java.util.List;

public interface EmployeeExperienceService {

    EmployeeExperience addExperience(EmployeeExperience experience);

    EmployeeExperience updateExperience(Long id, EmployeeExperience experience);

    EmployeeExperience getExperienceById(Long id);

    List<EmployeeExperience> getExperienceByEmployee(Long employeeId);

    List<EmployeeExperience> getAllExperience();

    void deleteExperience(Long id);

}