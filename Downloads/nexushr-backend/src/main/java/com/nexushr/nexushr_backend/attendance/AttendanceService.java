package com.nexushr.nexushr_backend.attendance;

import java.util.List;

public interface AttendanceService {

    AttendanceResponseDTO markAttendance(AttendanceRequestDTO requestDTO);

    AttendanceResponseDTO updateAttendance(Long id, AttendanceRequestDTO requestDTO);

    AttendanceResponseDTO getAttendanceById(Long id);

    List<AttendanceResponseDTO> getAllAttendance();

    List<AttendanceResponseDTO> getAttendanceByEmployee(Long employeeId);

    void deleteAttendance(Long id);

}