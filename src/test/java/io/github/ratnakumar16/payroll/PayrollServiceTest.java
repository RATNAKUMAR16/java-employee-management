package io.github.ratnakumar16.payroll;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class PayrollServiceTest {
    @Test
    void calculatesPayslipAndTotalPayroll() {
        PayrollService service = new PayrollService();
        service.addEmployee(new Employee("E1", "Rohan", "ECE", new BigDecimal("40000"), new BigDecimal("5000")));
        service.addEmployee(new Employee("E2", "Meera", "Embedded", new BigDecimal("50000"), new BigDecimal("10000")));

        Payslip p1 = service.generatePayslip("E1");
        assertEquals(new BigDecimal("45000.00"), p1.grossPay());
        assertEquals(new BigDecimal("4800.00"), p1.pfDeduction());
        assertEquals(new BigDecimal("2250.00"), p1.taxDeduction());
        assertEquals(new BigDecimal("37950.00"), p1.netPay());

        Payslip p2 = service.generatePayslip("E2");
        assertEquals(new BigDecimal("60000.00"), p2.grossPay());
        assertEquals(new BigDecimal("6000.00"), p2.taxDeduction());
        assertEquals(new BigDecimal("48000.00"), p2.netPay());
        assertEquals(new BigDecimal("85950.00"), service.totalMonthlyNetPayroll());
    }

    @Test
    void rejectsDuplicateAndNegativeValues() {
        PayrollService service = new PayrollService();
        Employee e = new Employee("E1", "Rohan", "ECE", BigDecimal.TEN, BigDecimal.ZERO);
        service.addEmployee(e);
        assertThrows(IllegalArgumentException.class, () -> service.addEmployee(e));
        assertThrows(IllegalArgumentException.class, () -> new Employee("E2", "X", "ECE", new BigDecimal("-1"), BigDecimal.ZERO));
    }
}
