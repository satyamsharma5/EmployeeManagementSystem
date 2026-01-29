import java.time.LocalDate;
import java.util.*;

public class EmployeeManagementSystem {
    private ArrayList<Employee> employees = new ArrayList<>();
    private HashMap<String, Employee> employeeMap = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new EmployeeManagementSystem().run();
    }

    public void run() {
        // Preload sample employees for demo output
        employees.add(new Employee("E002", "Bob Wilson", "Marketing", "Manager", 95000, LocalDate.of(2024,1,10)));
        employees.add(new Employee("E003", "Carol Davis", "HR", "Specialist", 75000, LocalDate.of(2024,1,5)));
        employees.add(new Employee("E004", "David Brown", "Engineering", "Senior Dev", 105000, LocalDate.of(2024,1,12)));
        for (Employee e : employees) employeeMap.put(e.getId(), e);

        int choice;
        do {
            System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Reports");
            System.out.println("7. Save to File");
            System.out.println("8. Load from File");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> searchEmployee();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> generateReports();
                case 7 -> EmployeeFileHandler.save(employees);
                case 8 -> {
                    employees = EmployeeFileHandler.load();
                    employeeMap.clear();
                    for (Employee e : employees) employeeMap.put(e.getId(), e);
                }
                case 9 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 9);
    }

    private void addEmployee() {
        System.out.println("\n=== ADD NEW EMPLOYEE ===");
        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Position: ");
        String pos = sc.nextLine();
        System.out.print("Enter Salary: ");
        double sal = Double.parseDouble(sc.nextLine());
        LocalDate joinDate = LocalDate.of(2024,1,15); // fixed for demo

        Employee e = new Employee(id, name, dept, pos, sal, joinDate);
        employees.add(e);
        employeeMap.put(id, e);
        System.out.println("✅ Employee added successfully!");
        EmployeeFileHandler.save(employees);
    }

    private void viewAllEmployees() {
        System.out.println("\n=== ALL EMPLOYEES ===");
        System.out.printf("%-10s %-20s %-15s %-15s %-10s %-12s\n", "ID","Name","Department","Position","Salary","Join Date");
        System.out.println("------------------------------------------------------------------------------------------");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    private void searchEmployee() {
        System.out.println("\n=== SEARCH EMPLOYEE ===");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");
        System.out.print("Enter choice: ");
        int ch = Integer.parseInt(sc.nextLine());

        List<Employee> results = new ArrayList<>();
        switch (ch) {
            case 1 -> {
                System.out.print("Enter ID: ");
                String id = sc.nextLine();
                Employee e = employeeMap.get(id);
                if (e != null) results.add(e);
            }
            case 2 -> {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                for (Employee e : employees) if (e.getName().equalsIgnoreCase(name)) results.add(e);
            }
            case 3 -> {
                System.out.print("Enter Department: ");
                String dept = sc.nextLine();
                for (Employee e : employees) if (e.getDepartment().equalsIgnoreCase(dept)) results.add(e);
            }
        }

        System.out.println("\n🔍 Search Results (" + results.size() + " employees found):");
        for (Employee e : results) {
            System.out.println("ID: " + e.getId() + ", Name: " + e.getName() +
                               ", Dept: " + e.getDepartment() +
                               ", Position: " + e.getPosition() +
                               ", Salary: ₹" + String.format("%.2f", e.getSalary()) +
                               ", Joined: " + e.getJoinDate());
        }
    }

    private void updateEmployee() {
        System.out.println("\n=== UPDATE EMPLOYEE ===");
        System.out.print("Enter Employee ID to update: ");
        String id = sc.nextLine();
        Employee e = employeeMap.get(id);

        if (e != null) {
            System.out.print("Enter new Name (" + e.getName() + "): ");
            e.setName(sc.nextLine());
            System.out.print("Enter new Department (" + e.getDepartment() + "): ");
            e.setDepartment(sc.nextLine());
            System.out.print("Enter new Position (" + e.getPosition() + "): ");
            e.setPosition(sc.nextLine());
            System.out.print("Enter new Salary (" + e.getSalary() + "): ");
            e.setSalary(Double.parseDouble(sc.nextLine()));

            System.out.println("✅ Employee updated successfully!");
            EmployeeFileHandler.save(employees);
        } else {
            System.out.println("❌ Employee not found!");
        }
    }

    private void deleteEmployee() {
        System.out.println("\n=== DELETE EMPLOYEE ===");
        System.out.print("Enter Employee ID to delete: ");
        String id = sc.nextLine();
        Employee e = employeeMap.remove(id);

        if (e != null) {
            employees.remove(e);
            System.out.println("✅ Employee deleted successfully!");
            EmployeeFileHandler.save(employees);
        } else {
            System.out.println("❌ Employee not found!");
        }
    }

    private void generateReports() {
        System.out.println("\n=== EMPLOYEE REPORTS ===");
        System.out.println("1. Department-wise Summary");
        System.out.println("2. Salary Statistics");
        System.out.println("3. Employee Count by Position");
        System.out.print("Enter choice: ");
        int ch = Integer.parseInt(sc.nextLine());

        switch (ch) {
            case 1 -> EmployeeReportGenerator.departmentSummary(employees);
            case 2 -> EmployeeReportGenerator.salaryStatistics(employees);
            case 3 -> {
                Map<String, Long> positionCount = employees.stream()
                        .collect(java.util.stream.Collectors.groupingBy(Employee::getPosition, java.util.stream.Collectors.counting()));
                System.out.println("\n📊 Employee Count by Position:");
                positionCount.forEach((pos, count) -> System.out.println("• " + pos + ": " + count));
            }
            default -> System.out.println("Invalid choice!");
        }
    }
}