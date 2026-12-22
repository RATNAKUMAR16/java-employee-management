public final class SmokeTest {
    public static void main(String[] args) {
        EmployeeDirectory directory = new EmployeeDirectory();
        directory.add(new EmployeeDirectory.Employee("E1", "Example", "ECE", 0));
        assert directory.byDepartment("ece").size() == 1;
        try { directory.add(new EmployeeDirectory.Employee("E1", "Other", "ECE", 1)); throw new AssertionError("duplicate accepted"); }
        catch (IllegalArgumentException expected) { }
    }
}
