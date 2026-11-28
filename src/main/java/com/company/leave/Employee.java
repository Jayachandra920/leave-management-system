package com.company.leave;

public class Employee {

    private String name;
    private int employeeId;
    private int leaveBalance;

    public Employee(String name, int employeeId, int leaveBalance) {
        this.name = name;
        this.employeeId = employeeId;
        this.leaveBalance = leaveBalance;
    }

    public String getName() {
        return name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getLeaveBalance() {
        return leaveBalance;
    }

    public void deductLeave(int days) {
        if (days > 0 && days <= leaveBalance) {
            leaveBalance = leaveBalance - days;
        }
    }
}
