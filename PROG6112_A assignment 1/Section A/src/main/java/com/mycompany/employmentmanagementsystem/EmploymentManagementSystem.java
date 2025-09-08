/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employmentmanagementsystem;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class EmploymentManagementSystem {
    private static Employee[] employees = new Employee[10];
    private static int employeeCount = 0;
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("️ Welcome to the Fun Employee Performance & Reward System! ️");
        System.out.println("=============================================================");
        System.out.println("INTRODUCTION TO INHERITANCE:");
        System.out.println(" Employee (Base Class): Common properties for all employees");
        System.out.println(" Manager (Subclass): Extends Employee with team management features");
        System.out.println(" Developer (Subclass): Extends Employee with technical skills");
        System.out.println("=============================================================");
        
        boolean exit = false;
        while (!exit) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    setEmployeeTarget();
                    break;
                case 3:
                    displayAllEmployees();
                    break;
                case 4:
                    sortEmployeesByName();
                    break;
                case 5:
                    calculateMonthlyPayout();
                    break;
                case 6:
                    displayDepartmentStats();
                    break;
                case 7:
                    searchEmployee();
                    break;
                case 8:
                    updateEmployee();
                    break;
                case 9:
                    removeEmployee();
                    break;
                case 10:
                    resizeEmployeeArray();
                    break;
                case 11:
                    System.out.println("Thank you for using the system! Goodbye! ");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add New Employee");
        System.out.println("2. Set Employee Target Achievement");
        System.out.println("3. Display All Employees");
        System.out.println("4. Sort Employees by Name (Bubble Sort)");
        System.out.println("5. Calculate Monthly Payout");
        System.out.println("6. Display Department Statistics");
        System.out.println("7. Search Employee");
        System.out.println("8. Update Employee");
        System.out.println("9. Remove Employee");
        System.out.println("10. Resize Employee Array");
        System.out.println("11. Exit");
    }
    
    // Advanced Array Feature: Dynamic Resizing
    private static void resizeEmployeeArray() {
        System.out.println("\n--- Resize Employee Array ---");
        System.out.println("Current array size: " + employees.length);
        System.out.println("Current employee count: " + employeeCount);
        
        int newSize = getIntInput("Enter new array size (must be >= " + employeeCount + "): ");
        
        if (newSize < employeeCount) {
            System.out.println("Error: New size cannot be less than current employee count!");
            return;
        }
        
        employees = Arrays.copyOf(employees, newSize);
        System.out.println("Array resized successfully! New capacity: " + employees.length);
    }
    
    // Advanced Array Feature: Search Employee
    private static void searchEmployee() {
        System.out.println("\n--- Search Employee ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");
        
        int choice = getIntInput("Choose search option: ");
        
        switch (choice) {
            case 1:
                int id = getIntInput("Enter employee ID: ");
                Employee emp = findEmployeeById(id);
                if (emp != null) {
                    displayEmployeeDetails(emp);
                } else {
                    System.out.println("Employee not found!");
                }
                break;
            case 2:
                String name = getStringInput("Enter employee name: ");
                searchEmployeesByName(name);
                break;
            case 3:
                String dept = getStringInput("Enter department: ");
                searchEmployeesByDepartment(dept);
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void searchEmployeesByName(String name) {
        boolean found = false;
        System.out.println("\nSearch results for name: " + name);
        System.out.println("==================================================");
        
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getName().toLowerCase().contains(name.toLowerCase())) {
                displayEmployeeDetails(employees[i]);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No employees found with that name.");
        }
    }
    
    private static void searchEmployeesByDepartment(String department) {
        boolean found = false;
        System.out.println("\nSearch results for department: " + department);
        System.out.println("==================================================");
        
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getDepartment().equalsIgnoreCase(department)) {
                displayEmployeeDetails(employees[i]);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No employees found in that department.");
        }
    }
    
    // Advanced Array Feature: Update Employee
    private static void updateEmployee() {
        System.out.println("\n--- Update Employee ---");
        int id = getIntInput("Enter employee ID to update: ");
        
        Employee employee = findEmployeeById(id);
        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }
        
        System.out.println("Current employee details:");
        displayEmployeeDetails(employee);
        
        System.out.println("\nWhat would you like to update?");
        System.out.println("1. Name");
        System.out.println("2. Department");
        System.out.println("3. Base Salary");
        System.out.println("4. Target Achievement");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1:
                String newName = getStringInput("Enter new name: ");
                // Note: In real application, you'd have setters for these properties
                System.out.println("Name update functionality would be implemented here");
                break;
            case 2:
                String newDept = getStringInput("Enter new department: ");
                System.out.println("Department update functionality would be implemented here");
                break;
            case 3:
                double newSalary = getDoubleInput("Enter new salary: ");
                System.out.println("Salary update functionality would be implemented here");
                break;
            case 4:
                boolean achieved = getStringInput("Achieved target? (yes/no): ").equalsIgnoreCase("yes");
                employee.setTargetAchieved(achieved);
                System.out.println("Target status updated!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    // Advanced Array Feature: Remove Employee
    private static void removeEmployee() {
        System.out.println("\n--- Remove Employee ---");
        int id = getIntInput("Enter employee ID to remove: ");
        
        int index = -1;
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getId() == id) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Employee not found!");
            return;
        }
        
        // Shift elements to remove the employee
        for (int i = index; i < employeeCount - 1; i++) {
            employees[i] = employees[i + 1];
        }
        employees[employeeCount - 1] = null;
        employeeCount--;
        
        System.out.println("Employee removed successfully!");
    }
    
    private static void displayEmployeeDetails(Employee emp) {
        System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Department: " + emp.getDepartment());
        System.out.println("Base Salary: $" + emp.getBaseSalary());
        System.out.println("Target Achieved: " + (emp.isTargetAchieved() ? "Yes" : "No"));
        
        // Demonstrate polymorphism - different behavior based on actual class
        if (emp instanceof Manager) {
            Manager manager = (Manager) emp;
            System.out.println("Type: Manager");
            System.out.println("Team Size: " + manager.getTeamSize());
            System.out.println("Project: " + manager.getProjectName());
        } else if (emp instanceof Developer) {
            Developer developer = (Developer) emp;
            System.out.println("Type: Developer");
            System.out.println("Language: " + developer.getProgrammingLanguage());
            System.out.println("Bugs Fixed: " + developer.getBugsFixed());
        } else {
            System.out.println("Type: Regular Employee");
        }
        System.out.println("-----------------------------------");
    }
    
    // Rest of your existing methods (addEmployee, setEmployeeTarget, etc.) remain the same
    private static void addEmployee() {
        if (employeeCount >= employees.length) {
            System.out.println("Employee capacity reached! Resizing array...");
            employees = Arrays.copyOf(employees, employees.length * 2);
            System.out.println("New array capacity: " + employees.length);
        }
        
        System.out.println("\n--- Add New Employee ---");
        int id = getIntInput("Enter employee ID: ");
        
        // Check if ID already exists
        if (findEmployeeById(id) != null) {
            System.out.println("Employee ID already exists! Please use a unique ID.");
            return;
        }
        
        String name = getStringInput("Enter employee name: ");
        String department = getStringInput("Enter department: ");
        double salary = getDoubleInput("Enter base salary: ");
        
        System.out.println("Select employee type:");
        System.out.println("1. Regular Employee");
        System.out.println("2. Manager");
        System.out.println("3. Developer");
        int type = getIntInput("Enter choice: ");
        
        switch (type) {
            case 1:
                employees[employeeCount++] = new Employee(id, name, department, salary);
                break;
            case 2:
                int teamSize = getIntInput("Enter team size: ");
                String project = getStringInput("Enter project name: ");
                employees[employeeCount++] = new Manager(id, name, department, salary, teamSize, project);
                break;
            case 3:
                String language = getStringInput("Enter programming language: ");
                int bugsFixed = getIntInput("Enter number of bugs fixed: ");
                employees[employeeCount++] = new Developer(id, name, department, salary, language, bugsFixed);
                break;
            default:
                System.out.println("Invalid type! Creating regular employee.");
                employees[employeeCount++] = new Employee(id, name, department, salary);
        }
        
        System.out.println("Employee added successfully! ");
    }
    
    private static void setEmployeeTarget() {
        System.out.println("\n--- Set Target Achievement ---");
        int id = getIntInput("Enter employee ID: ");
        
        Employee employee = findEmployeeById(id);
        if (employee == null) {
            System.out.println("Employee not found! ");
            return;
        }
        
        boolean achieved = getStringInput("Did the employee achieve target? (yes/no): ")
                          .equalsIgnoreCase("yes");
        employee.setTargetAchieved(achieved);
        
        if (achieved) {
            System.out.println("Target marked as achieved! Bonus and coffee vouchers added. ️");
        } else {
            System.out.println("Target marked as not achieved.");
        }
    }
    
    private static void displayAllEmployees() {
        if (employeeCount == 0) {
            System.out.println("No employees to display!");
            return;
        }
        
        System.out.println("\n--- All Employees ---");
        System.out.println("==================================================================================================================================");
        System.out.printf("| %-4s | %-15s | %-12s | %-10s | %-8s | %-4s | %-7s | %-8s | %-15s | %-18s | %-10s |%n",
                "ID", "Name", "Department", "Salary", "Bonus", "Coffee", "Target", "Team Size", "Project", "Language", "Bugs Fixed");
        System.out.println("==================================================================================================================================");
        
        for (int i = 0; i < employeeCount; i++) {
            employees[i].displayInfo();
        }
        
        System.out.println("==================================================================================================================================");
    }
    
    // Bubble sort implementation to sort employees by name
    private static void sortEmployeesByName() {
        if (employeeCount == 0) {
            System.out.println("No employees to sort!");
            return;
        }
        
        System.out.println("\nSorting employees by name using Bubble Sort...");
        
        // Bubble sort algorithm
        for (int i = 0; i < employeeCount - 1; i++) {
            for (int j = 0; j < employeeCount - i - 1; j++) {
                if (employees[j].getName().compareToIgnoreCase(employees[j+1].getName()) > 0) {
                    // Swap employees
                    Employee temp = employees[j];
                    employees[j] = employees[j+1];
                    employees[j+1] = temp;
                }
            }
        }
        
        System.out.println("Employees sorted successfully! ");
        displayAllEmployees();
    }
    
    private static void calculateMonthlyPayout() {
        if (employeeCount == 0) {
            System.out.println("No employees to calculate payout for!");
            return;
        }
        
        System.out.println("\n--- Monthly Payout Report ---");
        System.out.println("==================================================");
        System.out.printf("| %-4s | %-15s | %-12s | %-10s |%n", 
                "ID", "Name", "Department", "Total Payout");
        System.out.println("==================================================");
        
        double totalPayout = 0;
        for (int i = 0; i < employeeCount; i++) {
            Employee emp = employees[i];
            double payout = emp.getTotalSalary();
            totalPayout += payout;
            
            System.out.printf("| %-4d | %-15s | %-12s | $%-9.2f |%n",
                    emp.getId(), emp.getName(), emp.getDepartment(), payout);
        }
        
        System.out.println("==================================================");
        System.out.printf("Total company payout: $%.2f%n", totalPayout);
        System.out.println("==================================================");
    }
    
    private static void displayDepartmentStats() {
        if (employeeCount == 0) {
            System.out.println("No employees to generate statistics!");
            return;
        }
        
        System.out.println("\n--- Department Statistics ---");
        
        // Count employees and target achievements per department
        String[] departments = new String[employeeCount];
        int[] deptCounts = new int[employeeCount];
        int[] deptTargets = new int[employeeCount];
        int uniqueDepts = 0;
        
        for (int i = 0; i < employeeCount; i++) {
            String dept = employees[i].getDepartment();
            boolean found = false;
            
            for (int j = 0; j < uniqueDepts; j++) {
                if (departments[j].equals(dept)) {
                    deptCounts[j]++;
                    if (employees[i].isTargetAchieved()) {
                        deptTargets[j]++;
                    }
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                departments[uniqueDepts] = dept;
                deptCounts[uniqueDepts] = 1;
                deptTargets[uniqueDepts] = employees[i].isTargetAchieved() ? 1 : 0;
                uniqueDepts++;
            }
        }
        
        System.out.println("===============================================");
        System.out.printf("| %-15s | %-10s | %-15s |%n", "Department", "Employees", "Targets Achieved");
        System.out.println("===============================================");
        
        for (int i = 0; i < uniqueDepts; i++) {
            System.out.printf("| %-15s | %-10d | %-15d |%n", 
                    departments[i], deptCounts[i], deptTargets[i]);
        }
        
        System.out.println("===============================================");
    }
    
    private static Employee findEmployeeById(int id) {
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getId() == id) {
                return employees[i];
            }
        }
        return null;
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}