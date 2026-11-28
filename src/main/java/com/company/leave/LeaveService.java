package com.company.leave;

public class LeaveService {

    public boolean applyLeave(Employee employee, int days) {

        if (employee == null) {
            return false;
        }

        if (days <= 0) {
            return false;
        }

        if (days > employee.getLeaveBalance()) {
            return false;
        }

        employee.deductLeave(days);

        return true;
    }

    public String checkLeaveBalance(Employee employee) {

        if (employee == null) {
            return "Employee not found";
        }

        return "Available leave balance: "
                + employee.getLeaveBalance();
    }

    public String approveLeave(Employee employee, int days) {

        boolean result = applyLeave(employee, days);

        if (result) {
            return "Leave approved successfully";
        }

        return "Leave approval failed";
    }
}
