package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/experience")
@CrossOrigin(origins = "*")
public class EmployeeExperienceController {

    @Autowired
    private EmployeeExperienceService employeeExperienceService;

    // Add Experience
    @PostMapping
    public EmployeeExperience addExperience(@RequestBody EmployeeExperience experience) {

        return employeeExperienceService.addExperience(experience);
    }

    // Get All Experience
    @GetMapping
    public List<EmployeeExperience> getAllExperience() {

        return employeeExperienceService.getAllExperience();
    }

    // Get Experience By ID
    @GetMapping("/{id}")
    public EmployeeExperience getExperienceById(@PathVariable Long id) {

        return employeeExperienceService.getExperienceById(id);
    }

    // Get Experience By Employee ID
    @GetMapping("/employee/{employeeId}")
    public List<EmployeeExperience> getExperienceByEmployee(@PathVariable Long employeeId) {

        return employeeExperienceService.getExperienceByEmployee(employeeId);
    }

    // Update Experience
    @PutMapping("/{id}")
    public EmployeeExperience updateExperience(
            @PathVariable Long id,
            @RequestBody EmployeeExperience experience) {

        return employeeExperienceService.updateExperience(id, experience);
    }

    // Delete Experience
    @DeleteMapping("/{id}")
    public String deleteExperience(@PathVariable Long id) {

        employeeExperienceService.deleteExperience(id);

        return "Experience deleted successfully.";
    }
}