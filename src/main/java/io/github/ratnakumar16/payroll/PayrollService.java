package io.github.ratnakumar16.payroll;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public final class PayrollService {
    private static final BigDecimal PF_RATE = new BigDecimal("0.12");
    private static final BigDecimal TAX_LOW = new BigDecimal("0.05");
    private static final BigDecimal TAX_HIGH = new BigDecimal("0.10");
    private static final BigDecimal HIGH_TAX_THRESHOLD = new BigDecimal("50000.00");

    private final Map<String, Employee> employees = new LinkedHashMap<>();

    public void addEmployee(Employee employee) {
        Objects.requireNonNull(employee);
        if (employees.putIfAbsent(employee.id(), employee) != null) {
            throw new IllegalArgumentException("Duplicate employee ID: " + employee.id());
        }
    }

    public List<Employee> findByDepartment(String department) {
        return employees.values().stream()
                .filter(e -> e.department().equalsIgnoreCase(department))
                .toList();
    }

    public Payslip generatePayslip(String employeeId) {
        Employee e = employees.get(employeeId);
        if (e == null) throw new NoSuchElementException("Unknown employee: " + employeeId);
        BigDecimal gross = e.baseSalaryMonthly().add(e.allowanceMonthly()).setScale(2, RoundingMode.HALF_UP);
        BigDecimal pf = e.baseSalaryMonthly().multiply(PF_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal taxRate = gross.compareTo(HIGH_TAX_THRESHOLD) > 0 ? TAX_HIGH : TAX_LOW;
        BigDecimal tax = gross.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal net = gross.subtract(pf).subtract(tax).setScale(2, RoundingMode.HALF_UP);
        return new Payslip(e.id(), e.name(), e.department(), gross, tax, pf, net);
    }

    public BigDecimal totalMonthlyNetPayroll() {
        return employees.keySet().stream()
                .map(id -> generatePayslip(id).netPay())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
