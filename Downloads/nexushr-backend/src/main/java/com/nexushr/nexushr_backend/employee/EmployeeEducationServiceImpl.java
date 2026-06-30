package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeEducationServiceImpl implements EmployeeEducationService {

    @Autowired
    private EmployeeEducationRepository employeeEducationRepository;

    @Override
    public EmployeeEducation addEducation(EmployeeEducation education) {

        return employeeEducationRepository.save(education);
    }

    @Override
    public EmployeeEducation updateEducation(Long id, EmployeeEducation education) {

        EmployeeEducation existing = employeeEducationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        existing.setQualification(education.getQualification());
        existing.setInstitution(education.getInstitution());
        existing.setUniversity(education.getUniversity());
        existing.setPassingYear(education.getPassingYear());
        existing.setPercentage(education.getPercentage());
        existing.setCertificatePath(education.getCertificatePath());

        return employeeEducationRepository.save(existing);
    }

    @Override
    public EmployeeEducation getEducationById(Long id) {

        return employeeEducationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Education not found"));
    }

    @Override
    public List<EmployeeEducation> getEducationByEmployee(Long employeeId) {

        return employeeEducationRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<EmployeeEducation> getAllEducation() {

        return employeeEducationRepository.findAll();
    }

    @Override
    public void deleteEducation(Long id) {

        employeeEducationRepository.deleteById(id);
    }
}