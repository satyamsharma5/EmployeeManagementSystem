Employee Management System (Java)

## 📌 Overview
A console-based Employee Management System built in Java.  
It demonstrates core concepts of **Object-Oriented Programming**, **Collections (ArrayList & HashMap)**, **File Persistence**, and **Exception Handling**.  
The system allows CRUD operations, searching, and generating reports on employee data.

---

## 🛠️ Features
- **Employee Class** with attributes: ID, Name, Department, Position, Salary, Join Date
- **CRUD Operations**: Create, Read, Update, Delete employees
- **Collections**: 
  - `ArrayList` for storing employees
  - `HashMap` for quick lookup by ID
- **File Persistence**: Save and load employee data using serialization
- **Search Functionality**: Search employees by ID, Name, or Department
- **Reports**:
  - Salary statistics (total, average, highest, lowest)
  - Department-wise summary
  - Employee count by position
- **Exception Handling** for file operations and invalid inputs
- **Menu-driven Console Interface** for easy interaction

---

## 📂 Project Structure

EmployeeManagementSystemProject/ ├── Employee.java               # Employee entity class ├── EmployeeFileHandler.java    # Handles file save/load operations ├── EmployeeReportGenerator.java# Generates reports └── EmployeeManagementSystem.java # Main menu-driven application


---

## ▶️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/satyamsharma5/EmployeeManagementSystem.git
   cd EmployeeManagementSystemProject

Compile the project:

javac *.java

Run the application:

java EmployeeManagementSystem

📊 Sample Output

=== EMPLOYEE MANAGEMENT SYSTEM ===
1. Add New Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Generate Reports
7. Save to File
8. Load from File
9. Exit
Enter your choice: 2

=== ALL EMPLOYEES ===
ID        Name                 Department      Position        Salary      Join Date
------------------------------------------------------------------------------------------
E001      Alice Johnson        Engineering     Software Dev    ₹85000.00   2024-01-15
E002      Bob Wilson           Marketing       Manager         ₹95000.00   2024-01-10
E003      Carol Davis          HR              Specialist      ₹75000.00   2024-01-05
E004      David Brown          Engineering     Senior Dev      ₹105000.00  2024-01-12

📦 Deliverables

Complete Employee Management System with CRUD operations

File persistence implementation

HashMap for efficient employee lookup

Search functionality with multiple criteria

Exception handling implementation

Salary and department reports

👨‍💻 Author

Developed by Satyam Sharma
BCA student
