package com.nexushr.nexushr_backend.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
public class EmployeeDocumentController {

    @Autowired
    private EmployeeDocumentService employeeDocumentService;

    @PostMapping
    public EmployeeDocument addDocument(@RequestBody EmployeeDocument document) {

        return employeeDocumentService.addDocument(document);
    }

    @GetMapping
    public List<EmployeeDocument> getAllDocuments() {

        return employeeDocumentService.getAllDocuments();
    }

    @GetMapping("/{id}")
    public EmployeeDocument getDocumentById(@PathVariable Long id) {

        return employeeDocumentService.getDocumentById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeDocument> getDocumentsByEmployee(@PathVariable Long employeeId) {

        return employeeDocumentService.getDocumentsByEmployee(employeeId);
    }

    @PutMapping("/{id}")
    public EmployeeDocument updateDocument(
            @PathVariable Long id,
            @RequestBody EmployeeDocument document) {

        return employeeDocumentService.updateDocument(id, document);
    }

    @DeleteMapping("/{id}")
    public String deleteDocument(@PathVariable Long id) {

        employeeDocumentService.deleteDocument(id);

        return "Document deleted successfully.";
    }
}