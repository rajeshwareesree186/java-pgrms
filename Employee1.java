
import java.util.Scanner;

public class Employee1 {

    static class Employee {

        private int employeeId;
        private String name;
        private double basicSalary;
        private String department;

        // Parameterized constructor
        Employee(int employeeId, String name,
                 double basicSalary, String department) {

            this.employeeId = employeeId;
            this.name = name;
            this.basicSalary = basicSalary;
            this.department = department;
        }

        // Calculate HRA
        double calculateHRA() {
            return basicSalary * 0.20;
        }

        // Calculate DA
        double calculateDA() {
            return basicSalary * 0.10;
        }

        // Calculate Gross Salary
        double calculateGrossSalary() {
            return basicSalary + calculateHRA() + calculateDA();
        }

        // Calculate Deduction
        double calculateDeduction() {
            return basicSalary * 0.05;
        }

        // Calculate Net Salary
        double calculateNetSalary() {
            return calculateGrossSalary() - calculateDeduction();
        }

        // Display Employee Salary Report
        void displayDetails() {

            System.out.println("\n===== EMPLOYEE SALARY REPORT =====");

            System.out.println("Employee ID: " + employeeId);
            System.out.println("Employee Name: " + name);
            System.out.println("Department: " + department);

            System.out.println("Basic Salary: " + basicSalary);
            System.out.println("HRA: " + calculateHRA());
            System.out.println("DA: " + calculateDA());

            System.out.println("Gross Salary: " + calculateGrossSalary());

            System.out.println("Deduction: " + calculateDeduction());

            System.out.println("Net Salary: " + calculateNetSalary());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of employees:");
        int n = sc.nextInt();

        Employee[] employees = new Employee[n];

        // Create multiple employee objects
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine();

            System.out.println("Enter Basic Salary:");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter Department:");
            String department = sc.nextLine();

            employees[i] = new Employee(id, name, salary, department);
        }

        // Display individual salary reports
        for (int i = 0; i < n; i++) {
            employees[i].displayDetails();
        }

        sc.close();
    }
}
