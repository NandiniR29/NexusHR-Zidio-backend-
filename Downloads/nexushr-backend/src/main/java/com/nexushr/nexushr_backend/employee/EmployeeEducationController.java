package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/education")
@CrossOrigin(origins = "*")
public class EmployeeEducationController {

    @Autowired
    private EmployeeEducationService employeeEducationService;

    @PostMapping
    public EmployeeEducation addEducation(@RequestBody EmployeeEducation education) {

        return employeeEducationService.addEducation(education);
    }

    @GetMapping
    public List<EmployeeEducation> getAllEducation() {

        return employeeEducationService.getAllEducation();
    }

    @GetMapping("/{id}")
    public EmployeeEducation getEducationById(@PathVariable Long id) {

        return employeeEducationService.getEducationById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeEducation> getEducationByEmployee(@PathVariable Long employeeId) {

        return employeeEducationService.getEducationByEmployee(employeeId);
    }

    @PutMapping("/{id}")
    public EmployeeEducation updateEducation(
            @PathVariable Long id,
            @RequestBody EmployeeEducation education) {

        return employeeEducationService.updateEducation(id, education);
    }

    @DeleteMapping("/{id}")
    public String deleteEducation(@PathVariable Long id) {

        employeeEducationService.deleteEducation(id);

        return "Education deleted successfully.";
    }
}