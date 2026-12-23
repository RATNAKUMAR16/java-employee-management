package io.github.ratnakumar16.payroll;

import java.math.BigDecimal;

public record Payslip(String employeeId, String employeeName, String department,
                      BigDecimal grossPay, BigDecimal taxDeduction, BigDecimal pfDeduction, BigDecimal netPay) { }
