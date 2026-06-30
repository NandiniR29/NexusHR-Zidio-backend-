package com.nexushr.nexushr_backend.employee;

import java.util.List;

public interface EmployeeDocumentService {

    EmployeeDocument addDocument(EmployeeDocument document);

    EmployeeDocument updateDocument(Long id, EmployeeDocument document);

    EmployeeDocument getDocumentById(Long id);

    List<EmployeeDocument> getDocumentsByEmployee(Long employeeId);

    List<EmployeeDocument> getAllDocuments();

    void deleteDocument(Long id);

}