
import java.util.Scanner;

public class EmployeeAccount1 {

    static class EmployeeAccount {

        private int employeeId;
        private String username;
        private String password;
        private String accessLevel;

        // Parameterized constructor
        EmployeeAccount(int employeeId, String username,
                        String password, String accessLevel) {

            this.employeeId = employeeId;
            this.username = username;
            this.password = password;
            this.accessLevel = accessLevel;
        }

        // Verify old password
        boolean verifyPassword(String oldPassword) {

            return password.equals(oldPassword);
        }

        // Update password
        void updatePassword(String oldPassword, String newPassword) {

            if (verifyPassword(oldPassword)) {

                if (newPassword != null && !newPassword.trim().isEmpty()
                    && !newPassword.equals(password)) {

                    password = newPassword;

                    System.out.println("Password updated successfully");
                }
                else {
                    System.out.println("Invalid or same password");
                }
            }
            else {
                System.out.println("Incorrect old password");
            }
        }

        // Display employee details
        void displayDetails() {

            System.out.println("\n===== EMPLOYEE DETAILS =====");

            System.out.println("Employee ID: " + employeeId);
            System.out.println("Username: " + username);
            System.out.println("Access Level: " + accessLevel);

            System.out.println("Password: ********");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of employees:");
        int n = sc.nextInt();
        sc.nextLine();

        EmployeeAccount[] employees = new EmployeeAccount[n];

        // Create multiple employee objects
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Username:");
            String username = sc.nextLine();

            System.out.println("Enter Password:");
            String password = sc.nextLine();

            System.out.println("Enter Access Level:");
            String access = sc.nextLine();

            employees[i] = new EmployeeAccount(
                id, username, password, access
            );
        }

        while (true) {

            System.out.println("\n===== EMPLOYEE ACCESS MANAGEMENT =====");

            System.out.println("1. Display Employee Details");
            System.out.println("2. Update Password");
            System.out.println("3. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter Employee ID:");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < n; i++) {

                        if (employees[i].employeeId == searchId) {

                            employees[i].displayDetails();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee not found");
                    }

                    break;

                case 2:

                    System.out.println("Enter Employee ID:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    EmployeeAccount selected = null;

                    for (int i = 0; i < n; i++) {

                        if (employees[i].employeeId == id) {
                            selected = employees[i];
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Employee not found");
                    }
                    else {

                        System.out.println("Enter Old Password:");
                        String oldPassword = sc.nextLine();

                        System.out.println("Enter New Password:");
                        String newPassword = sc.nextLine();

                        selected.updatePassword(oldPassword, newPassword);
                    }

                    break;

                case 3:
                    System.out.println("Program ended");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
