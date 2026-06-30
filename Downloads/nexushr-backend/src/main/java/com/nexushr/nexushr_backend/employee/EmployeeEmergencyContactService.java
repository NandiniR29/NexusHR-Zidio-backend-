package com.nexushr.nexushr_backend.employee;

import java.util.List;

public interface EmployeeEmergencyContactService {

    EmployeeEmergencyContact addEmergencyContact(EmployeeEmergencyContact contact);

    EmployeeEmergencyContact updateEmergencyContact(Long id, EmployeeEmergencyContact contact);

    EmployeeEmergencyContact getEmergencyContactById(Long id);

    List<EmployeeEmergencyContact> getEmergencyContactByEmployee(Long employeeId);

    List<EmployeeEmergencyContact> getAllEmergencyContacts();

    void deleteEmergencyContact(Long id);

}