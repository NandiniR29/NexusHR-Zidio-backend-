package com.nexushr.nexushr_backend.leave;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nexushr.nexushr_backend.employee.Employee;
import com.nexushr.nexushr_backend.employee.EmployeeRepository;

@Service
public class LeaveServiceImpl implements LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public LeaveResponseDTO applyLeave(LeaveRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(requestDTO.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Leave leave = new Leave();

        leave.setEmployee(employee);
        leave.setLeaveType(requestDTO.getLeaveType());
        leave.setStartDate(requestDTO.getStartDate());
        leave.setEndDate(requestDTO.getEndDate());
        leave.setTotalDays(requestDTO.getTotalDays());
        leave.setReason(requestDTO.getReason());

        leave.setStatus("PENDING");
        leave.setAppliedDate(LocalDate.now());

        Leave savedLeave = leaveRepository.save(leave);

        return mapToDTO(savedLeave);
    }

    @Override
    public LeaveResponseDTO updateLeave(Long id, LeaveRequestDTO requestDTO) {

        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setLeaveType(requestDTO.getLeaveType());
        leave.setStartDate(requestDTO.getStartDate());
        leave.setEndDate(requestDTO.getEndDate());
        leave.setTotalDays(requestDTO.getTotalDays());
        leave.setReason(requestDTO.getReason());

        return mapToDTO(leaveRepository.save(leave));
    }

    @Override
    public LeaveResponseDTO approveLeave(Long id, String approvedBy) {

        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("APPROVED");
        leave.setApprovedBy(approvedBy);
        leave.setApprovedDate(LocalDate.now());

        return mapToDTO(leaveRepository.save(leave));
    }

    @Override
    public LeaveResponseDTO rejectLeave(Long id, String approvedBy) {

        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("REJECTED");
        leave.setApprovedBy(approvedBy);
        leave.setApprovedDate(LocalDate.now());

        return mapToDTO(leaveRepository.save(leave));
    }

    @Override
    public LeaveResponseDTO getLeaveById(Long id) {

        return mapToDTO(
                leaveRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Leave not found"))
        );
    }

    @Override
    public List<LeaveResponseDTO> getAllLeaves() {

        return leaveRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveResponseDTO> getLeavesByEmployee(Long employeeId) {

        return leaveRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteLeave(Long id) {

        leaveRepository.deleteById(id);

    }

    private LeaveResponseDTO mapToDTO(Leave leave) {

        LeaveResponseDTO dto = new LeaveResponseDTO();

        dto.setId(leave.getId());
        dto.setEmployeeId(leave.getEmployee().getId());
        dto.setEmployeeCode(leave.getEmployee().getEmployeeCode());
        dto.setEmployeeName(
                leave.getEmployee().getFirstName() + " " +
                leave.getEmployee().getLastName());

        dto.setLeaveType(leave.getLeaveType());
        dto.setStartDate(leave.getStartDate());
        dto.setEndDate(leave.getEndDate());
        dto.setTotalDays(leave.getTotalDays());
        dto.setReason(leave.getReason());

        dto.setStatus(leave.getStatus());
        dto.setAppliedDate(leave.getAppliedDate());
        dto.setApprovedBy(leave.getApprovedBy());
        dto.setApprovedDate(leave.getApprovedDate());

        return dto;
    }
}