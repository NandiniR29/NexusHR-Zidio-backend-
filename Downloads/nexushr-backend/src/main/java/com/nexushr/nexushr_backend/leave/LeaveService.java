package com.nexushr.nexushr_backend.leave;

import java.util.List;

public interface LeaveService {

    LeaveResponseDTO applyLeave(LeaveRequestDTO requestDTO);

    LeaveResponseDTO updateLeave(Long id, LeaveRequestDTO requestDTO);

    LeaveResponseDTO approveLeave(Long id, String approvedBy);

    LeaveResponseDTO rejectLeave(Long id, String approvedBy);

    LeaveResponseDTO getLeaveById(Long id);

    List<LeaveResponseDTO> getAllLeaves();

    List<LeaveResponseDTO> getLeavesByEmployee(Long employeeId);

    void deleteLeave(Long id);

}