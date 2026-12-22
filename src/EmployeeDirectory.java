import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class EmployeeDirectory {
    public record Employee(String id, String name, String department, double salary) {
        public Employee {
            if (id == null || id.isBlank() || name == null || name.isBlank() || department == null || department.isBlank() || !Double.isFinite(salary) || salary < 0) throw new IllegalArgumentException("invalid employee fields");
        }
    }
    private final Map<String, Employee> employees = new LinkedHashMap<>();
    public void add(Employee employee) {
        if (employees.putIfAbsent(employee.id(), employee) != null) throw new IllegalArgumentException("duplicate employee ID");
    }
    public List<Employee> byDepartment(String department) {
        return employees.values().stream().filter(e -> e.department().equalsIgnoreCase(department)).toList();
    }
}
