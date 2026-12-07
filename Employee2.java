
import java.util.Scanner;

class Employee2 {
    int employeeId;
    String name;
    String department;

    Employee2(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    double calculateSalary() {
        return 0;
    }
}

class TeachingStaff extends Employee2 {
    String subject;
    int teachingHours;

    TeachingStaff(int employeeId, String name, String department,
                  String subject, int teachingHours) {
        super(employeeId, name, department);
        this.subject = subject;
        this.teachingHours = teachingHours;
    }

    @Override
    double calculateSalary() {
        return teachingHours * 500;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

class NonTeachingStaff extends Employee2 {
    String jobRole;
    int workingHours;

    NonTeachingStaff(int employeeId, String name, String department,
                     String jobRole, int workingHours) {
        super(employeeId, name, department);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }

    @Override
    double calculateSalary() {
        return workingHours * 300;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Teaching Staff");
        System.out.println("2. Non-Teaching Staff");
        System.out.print("Enter employee type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Teaching Hours: ");
            int hours = sc.nextInt();

            TeachingStaff teacher = new TeachingStaff(
                id, name, department, subject, hours
            );

            System.out.println("\n--- Teaching Staff Details ---");
            teacher.displayDetails();

        } else if (choice == 2) {
            System.out.print("Enter Job Role: ");
            String role = sc.nextLine();

            System.out.print("Enter Working Hours: ");
            int hours = sc.nextInt();

            NonTeachingStaff staff = new NonTeachingStaff(
                id, name, department, role, hours
            );

            System.out.println("\n--- Non-Teaching Staff Details ---");
            staff.displayDetails();

        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
