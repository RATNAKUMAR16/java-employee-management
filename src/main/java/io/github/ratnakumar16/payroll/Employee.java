package io.github.ratnakumar16.payroll;

import java.math.BigDecimal;

public record Employee(String id, String name, String department, BigDecimal baseSalaryMonthly, BigDecimal allowanceMonthly) {
    public Employee {
        if (id == null || id.isBlank() || name == null || name.isBlank() || department == null || department.isBlank()) {
            throw new IllegalArgumentException("ID, name, and department are required");
        }
        if (baseSalaryMonthly == null || baseSalaryMonthly.signum() < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative");
        }
        if (allowanceMonthly == null || allowanceMonthly.signum() < 0) {
            throw new IllegalArgumentException("Allowance cannot be negative");
        }
    }
}
