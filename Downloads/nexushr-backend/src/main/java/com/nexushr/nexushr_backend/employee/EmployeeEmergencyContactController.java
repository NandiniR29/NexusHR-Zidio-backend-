package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emergency-contacts")
@CrossOrigin(origins = "*")
public class EmployeeEmergencyContactController {

    @Autowired
    private EmployeeEmergencyContactService employeeEmergencyContactService;

    @PostMapping
    public EmployeeEmergencyContact addEmergencyContact(
            @RequestBody EmployeeEmergencyContact contact) {

        return employeeEmergencyContactService.addEmergencyContact(contact);
    }

    @GetMapping
    public List<EmployeeEmergencyContact> getAllEmergencyContacts() {

        return employeeEmergencyContactService.getAllEmergencyContacts();
    }

    @GetMapping("/{id}")
    public EmployeeEmergencyContact getEmergencyContactById(
            @PathVariable Long id) {

        return employeeEmergencyContactService.getEmergencyContactById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeEmergencyContact> getEmergencyContactByEmployee(
            @PathVariable Long employeeId) {

        return employeeEmergencyContactService.getEmergencyContactByEmployee(employeeId);
    }

    @PutMapping("/{id}")
    public EmployeeEmergencyContact updateEmergencyContact(
            @PathVariable Long id,
            @RequestBody EmployeeEmergencyContact contact) {

        return employeeEmergencyContactService.updateEmergencyContact(id, contact);
    }

    @DeleteMapping("/{id}")
    public String deleteEmergencyContact(@PathVariable Long id) {

        employeeEmergencyContactService.deleteEmergencyContact(id);

        return "Emergency Contact deleted successfully.";
    }
}