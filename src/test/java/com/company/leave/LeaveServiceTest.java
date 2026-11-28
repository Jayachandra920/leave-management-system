
package com.company.leave;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LeaveServiceTest {

    @Test
    public void testApplyLeaveSuccessfully() {

        Employee employee = new Employee("Jayachandra", 101, 20);
        LeaveService service = new LeaveService();

        boolean result = service.applyLeave(employee, 3);

        assertTrue(result);
        assertEquals(17, employee.getLeaveBalance());
    }

    @Test
    public void testApplyLeaveWithInsufficientBalance() {

        Employee employee = new Employee("Rahul", 102, 2);
        LeaveService service = new LeaveService();

        boolean result = service.applyLeave(employee, 5);

        assertFalse(result);
        assertEquals(2, employee.getLeaveBalance());
    }

    @Test
    public void testApplyZeroDays() {

        Employee employee = new Employee("Rahul", 102, 10);
        LeaveService service = new LeaveService();

        boolean result = service.applyLeave(employee, 0);

        assertFalse(result);
    }

    @Test
    public void testApplyNegativeDays() {

        Employee employee = new Employee("Rahul", 102, 10);
        LeaveService service = new LeaveService();

        boolean result = service.applyLeave(employee, -2);

        assertFalse(result);
    }

    @Test
    public void testCheckLeaveBalance() {

        Employee employee = new Employee("Jayachandra", 101, 20);
        LeaveService service = new LeaveService();

        String result = service.checkLeaveBalance(employee);

        assertEquals("Available leave balance: 20", result);
    }

    @Test
    public void testApplyLeaveForNullEmployee() {

        LeaveService service = new LeaveService();

        boolean result = service.applyLeave(null, 3);

        assertFalse(result);
    }
}
