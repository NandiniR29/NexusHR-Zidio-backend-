package com.nexushr.nexushr_backend.dashboard;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nexushr.nexushr_backend.attendance.AttendanceRepository;
import com.nexushr.nexushr_backend.employee.EmployeeRepository;
import com.nexushr.nexushr_backend.leave.LeaveRepository;
import com.nexushr.nexushr_backend.payroll.Payroll;
import com.nexushr.nexushr_backend.payroll.PayrollRepository;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private PayrollRepository payrollRepository;

    @Override
    public DashboardResponseDTO getDashboard() {

        DashboardResponseDTO dto = new DashboardResponseDTO();

        dto.setTotalEmployees(employeeRepository.count());

        dto.setActiveEmployees(
                employeeRepository.findAll()
                        .stream()
                        .filter(emp -> Boolean.TRUE.equals(emp.getActive()))
                        .count());

        dto.setInactiveEmployees(
                employeeRepository.findAll()
                        .stream()
                        .filter(emp -> Boolean.FALSE.equals(emp.getActive()))
                        .count());

        dto.setPresentEmployees(
                attendanceRepository.findByStatus("PRESENT").stream().count());

        dto.setAbsentEmployees(
                attendanceRepository.findByStatus("ABSENT").stream().count());

        dto.setEmployeesOnLeave(
                leaveRepository.findByStatus("APPROVED").stream().count());

        dto.setTotalPayrolls(payrollRepository.count());

        double totalSalary = payrollRepository.findAll()
                .stream()
                .mapToDouble(Payroll::getNetSalary)
                .sum();

        dto.setTotalSalaryPaid(totalSalary);

        return dto;
    }
}