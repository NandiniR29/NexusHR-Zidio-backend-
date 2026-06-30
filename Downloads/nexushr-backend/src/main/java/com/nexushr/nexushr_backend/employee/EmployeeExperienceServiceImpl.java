package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeExperienceServiceImpl implements EmployeeExperienceService {

    @Autowired
    private EmployeeExperienceRepository employeeExperienceRepository;

    @Override
    public EmployeeExperience addExperience(EmployeeExperience experience) {

        return employeeExperienceRepository.save(experience);
    }

    @Override
    public EmployeeExperience updateExperience(Long id, EmployeeExperience experience) {

        EmployeeExperience existing = employeeExperienceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Experience not found"));

        existing.setCompanyName(experience.getCompanyName());
        existing.setDesignation(experience.getDesignation());
        existing.setStartDate(experience.getStartDate());
        existing.setEndDate(experience.getEndDate());
        existing.setExperienceYears(experience.getExperienceYears());
        existing.setExperienceCertificate(experience.getExperienceCertificate());

        return employeeExperienceRepository.save(existing);
    }

    @Override
    public EmployeeExperience getExperienceById(Long id) {

        return employeeExperienceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Experience not found"));
    }

    @Override
    public List<EmployeeExperience> getExperienceByEmployee(Long employeeId) {

        return employeeExperienceRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<EmployeeExperience> getAllExperience() {

        return employeeExperienceRepository.findAll();
    }

    @Override
    public void deleteExperience(Long id) {

        employeeExperienceRepository.deleteById(id);
    }
}