package com.nexushr.nexushr_backend.dashboard;

public class DashboardResponseDTO {

    private Long totalEmployees;
    private Long activeEmployees;
    private Long inactiveEmployees;

    private Long presentEmployees;
    private Long absentEmployees;
    private Long employeesOnLeave;

    private Long totalPayrolls;

    private Double totalSalaryPaid;

    public DashboardResponseDTO() {
    }

    public Long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(Long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public Long getActiveEmployees() {
        return activeEmployees;
    }

    public void setActiveEmployees(Long activeEmployees) {
        this.activeEmployees = activeEmployees;
    }

    public Long getInactiveEmployees() {
        return inactiveEmployees;
    }

    public void setInactiveEmployees(Long inactiveEmployees) {
        this.inactiveEmployees = inactiveEmployees;
    }

    public Long getPresentEmployees() {
        return presentEmployees;
    }

    public void setPresentEmployees(Long presentEmployees) {
        this.presentEmployees = presentEmployees;
    }

    public Long getAbsentEmployees() {
        return absentEmployees;
    }

    public void setAbsentEmployees(Long absentEmployees) {
        this.absentEmployees = absentEmployees;
    }

    public Long getEmployeesOnLeave() {
        return employeesOnLeave;
    }

    public void setEmployeesOnLeave(Long employeesOnLeave) {
        this.employeesOnLeave = employeesOnLeave;
    }

    public Long getTotalPayrolls() {
        return totalPayrolls;
    }

    public void setTotalPayrolls(Long totalPayrolls) {
        this.totalPayrolls = totalPayrolls;
    }

    public Double getTotalSalaryPaid() {
        return totalSalaryPaid;
    }

    public void setTotalSalaryPaid(Double totalSalaryPaid) {
        this.totalSalaryPaid = totalSalaryPaid;
    }
}