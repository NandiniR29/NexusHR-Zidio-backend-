package com.nexushr.nexushr_backend.attendance;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nexushr.nexushr_backend.employee.Employee;
import com.nexushr.nexushr_backend.employee.EmployeeRepository;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public AttendanceResponseDTO markAttendance(AttendanceRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(requestDTO.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Attendance attendance = new Attendance();

        attendance.setEmployee(employee);
        attendance.setAttendanceDate(requestDTO.getAttendanceDate());
        attendance.setStatus(requestDTO.getStatus());
        attendance.setCheckInTime(requestDTO.getCheckInTime());
        attendance.setCheckOutTime(requestDTO.getCheckOutTime());
        attendance.setRemarks(requestDTO.getRemarks());

        Attendance savedAttendance = attendanceRepository.save(attendance);

        return mapToDTO(savedAttendance);
    }

    @Override
    public AttendanceResponseDTO updateAttendance(Long id, AttendanceRequestDTO requestDTO) {

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        attendance.setAttendanceDate(requestDTO.getAttendanceDate());
        attendance.setStatus(requestDTO.getStatus());
        attendance.setCheckInTime(requestDTO.getCheckInTime());
        attendance.setCheckOutTime(requestDTO.getCheckOutTime());
        attendance.setRemarks(requestDTO.getRemarks());

        Attendance updatedAttendance = attendanceRepository.save(attendance);

        return mapToDTO(updatedAttendance);
    }

    @Override
    public AttendanceResponseDTO getAttendanceById(Long id) {

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        return mapToDTO(attendance);
    }

    @Override
    public List<AttendanceResponseDTO> getAllAttendance() {

        return attendanceRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttendanceResponseDTO> getAttendanceByEmployee(Long employeeId) {

        return attendanceRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAttendance(Long id) {

        attendanceRepository.deleteById(id);

    }

    private AttendanceResponseDTO mapToDTO(Attendance attendance) {

        AttendanceResponseDTO dto = new AttendanceResponseDTO();

        dto.setId(attendance.getId());
        dto.setEmployeeId(attendance.getEmployee().getId());
        dto.setEmployeeCode(attendance.getEmployee().getEmployeeCode());
        dto.setEmployeeName(
                attendance.getEmployee().getFirstName() + " " +
                attendance.getEmployee().getLastName());

        dto.setAttendanceDate(attendance.getAttendanceDate());
        dto.setStatus(attendance.getStatus());
        dto.setCheckInTime(attendance.getCheckInTime());
        dto.setCheckOutTime(attendance.getCheckOutTime());
        dto.setRemarks(attendance.getRemarks());

        return dto;
    }
}