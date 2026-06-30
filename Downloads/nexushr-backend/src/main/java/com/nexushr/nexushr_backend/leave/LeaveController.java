package com.nexushr.nexushr_backend.leave;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin(origins = "*")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @PostMapping
    public LeaveResponseDTO applyLeave(@RequestBody LeaveRequestDTO requestDTO) {
        return leaveService.applyLeave(requestDTO);
    }

    @GetMapping
    public List<LeaveResponseDTO> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    @GetMapping("/{id}")
    public LeaveResponseDTO getLeaveById(@PathVariable Long id) {
        return leaveService.getLeaveById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<LeaveResponseDTO> getLeavesByEmployee(@PathVariable Long employeeId) {
        return leaveService.getLeavesByEmployee(employeeId);
    }

    @PutMapping("/{id}")
    public LeaveResponseDTO updateLeave(
            @PathVariable Long id,
            @RequestBody LeaveRequestDTO requestDTO) {

        return leaveService.updateLeave(id, requestDTO);
    }

    @PutMapping("/{id}/approve")
    public LeaveResponseDTO approveLeave(
            @PathVariable Long id,
            @RequestParam String approvedBy) {

        return leaveService.approveLeave(id, approvedBy);
    }

    @PutMapping("/{id}/reject")
    public LeaveResponseDTO rejectLeave(
            @PathVariable Long id,
            @RequestParam String approvedBy) {

        return leaveService.rejectLeave(id, approvedBy);
    }

    @DeleteMapping("/{id}")
    public String deleteLeave(@PathVariable Long id) {

        leaveService.deleteLeave(id);

        return "Leave deleted successfully.";
    }
}