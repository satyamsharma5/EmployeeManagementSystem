import java.util.*;

public class EmployeeReportGenerator {
    public static void salaryStatistics(ArrayList<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employees to report.");
            return;
        }

        double total = 0;
        double max = Double.MIN_VALUE, min = Double.MAX_VALUE;
        Employee maxEmp = null, minEmp = null;

        for (Employee e : employees) {
            total += e.getSalary();
            if (e.getSalary() > max) { max = e.getSalary(); maxEmp = e; }
            if (e.getSalary() < min) { min = e.getSalary(); minEmp = e; }
        }

        double avg = total / employees.size();

        System.out.println("\n💰 SALARY STATISTICS:");
        System.out.println("• Total Employees: " + employees.size());
        System.out.println("• Total Salary: ₹" + String.format("%.2f", total));
        System.out.println("• Average Salary: ₹" + String.format("%.2f", avg));
        System.out.println("• Highest Salary: ₹" + max + " (" + maxEmp.getName() + ")");
        System.out.println("• Lowest Salary: ₹" + min + " (" + minEmp.getName() + ")");
    }

    public static void departmentSummary(ArrayList<Employee> employees) {
        Map<String, List<Employee>> deptMap = new HashMap<>();
        for (Employee e : employees) {
            deptMap.computeIfAbsent(e.getDepartment(), k -> new ArrayList<>()).add(e);
        }

        System.out.println("\n🏢 DEPARTMENT SUMMARY:");
        for (String dept : deptMap.keySet()) {
            List<Employee> list = deptMap.get(dept);
            double avg = list.stream().mapToDouble(Employee::getSalary).average().orElse(0);
            System.out.println("• " + dept + ": " + list.size() + " employees, Average: ₹" + String.format("%.2f", avg));
        }
    }
}