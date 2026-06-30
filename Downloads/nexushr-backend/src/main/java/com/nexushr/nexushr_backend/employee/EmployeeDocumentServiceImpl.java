package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeDocumentServiceImpl implements EmployeeDocumentService {

    @Autowired
    private EmployeeDocumentRepository employeeDocumentRepository;

    @Override
    public EmployeeDocument addDocument(EmployeeDocument document) {

        return employeeDocumentRepository.save(document);
    }

    @Override
    public EmployeeDocument updateDocument(Long id, EmployeeDocument document) {

        EmployeeDocument existing = employeeDocumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        existing.setDocumentType(document.getDocumentType());
        existing.setFileName(document.getFileName());
        existing.setFilePath(document.getFilePath());
        existing.setFileType(document.getFileType());
        existing.setFileSize(document.getFileSize());
        existing.setVerified(document.getVerified());

        return employeeDocumentRepository.save(existing);
    }

    @Override
    public EmployeeDocument getDocumentById(Long id) {

        return employeeDocumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
    }

    @Override
    public List<EmployeeDocument> getDocumentsByEmployee(Long employeeId) {

        return employeeDocumentRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<EmployeeDocument> getAllDocuments() {

        return employeeDocumentRepository.findAll();
    }

    @Override
    public void deleteDocument(Long id) {

        employeeDocumentRepository.deleteById(id);
    }
}