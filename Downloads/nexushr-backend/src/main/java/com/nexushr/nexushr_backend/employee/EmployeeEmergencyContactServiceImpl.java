package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeEmergencyContactServiceImpl implements EmployeeEmergencyContactService {

    @Autowired
    private EmployeeEmergencyContactRepository employeeEmergencyContactRepository;

    @Override
    public EmployeeEmergencyContact addEmergencyContact(EmployeeEmergencyContact contact) {

        return employeeEmergencyContactRepository.save(contact);
    }

    @Override
    public EmployeeEmergencyContact updateEmergencyContact(Long id, EmployeeEmergencyContact contact) {

        EmployeeEmergencyContact existing = employeeEmergencyContactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emergency Contact not found"));

        existing.setEmployee(contact.getEmployee());
        existing.setContactName(contact.getContactName());
        existing.setRelationship(contact.getRelationship());
        existing.setPhoneNumber(contact.getPhoneNumber());
        existing.setAlternatePhoneNumber(contact.getAlternatePhoneNumber());
        existing.setEmail(contact.getEmail());
        existing.setAddress(contact.getAddress());
        existing.setPrimaryContact(contact.getPrimaryContact());

        return employeeEmergencyContactRepository.save(existing);
    }

    @Override
    public EmployeeEmergencyContact getEmergencyContactById(Long id) {

        return employeeEmergencyContactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emergency Contact not found"));
    }

    @Override
    public List<EmployeeEmergencyContact> getEmergencyContactByEmployee(Long employeeId) {

        return employeeEmergencyContactRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<EmployeeEmergencyContact> getAllEmergencyContacts() {

        return employeeEmergencyContactRepository.findAll();
    }

    @Override
    public void deleteEmergencyContact(Long id) {

        EmployeeEmergencyContact contact = employeeEmergencyContactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emergency Contact not found"));

        employeeEmergencyContactRepository.delete(contact);
    }
}