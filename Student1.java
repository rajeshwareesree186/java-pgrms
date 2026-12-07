
import java.util.Scanner;

public class Student1 {

    static class Student {

        private int studentId;
        private String name;
        private String department;
        private int mark1, mark2, mark3;

        // Parameterized constructor
        Student(int studentId, String name, String department,
                int mark1, int mark2, int mark3) {

            this.studentId = studentId;
            this.name = name;
            this.department = department;
            this.mark1 = mark1;
            this.mark2 = mark2;
            this.mark3 = mark3;
        }

        // Calculate total marks
        int calculateTotal() {
            return mark1 + mark2 + mark3;
        }

        // Calculate percentage
        double calculatePercentage() {
            return calculateTotal() / 3.0;
        }

        // Determine pass or fail
        String getResult() {

            if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
                return "PASS";
            }
            else {
                return "FAIL";
            }
        }

        // Display student details
        void displayDetails() {

            System.out.println("\nStudent ID: " + studentId);
            System.out.println("Name: " + name);
            System.out.println("Department: " + department);

            System.out.println("Mark 1: " + mark1);
            System.out.println("Mark 2: " + mark2);
            System.out.println("Mark 3: " + mark3);

            System.out.println("Total Marks: " + calculateTotal());

            System.out.println("Percentage: " + calculatePercentage() + "%");

            System.out.println("Result: " + getResult());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        // Create multiple student objects
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Student ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Student Name:");
            String name = sc.nextLine();

            System.out.println("Enter Department:");
            String department = sc.nextLine();

            System.out.println("Enter Marks in 3 Subjects:");

            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            if (m1 < 0 || m1 > 100 ||
                m2 < 0 || m2 > 100 ||
                m3 < 0 || m3 > 100) {

                System.out.println("Invalid marks. Enter again.");
                i--;
                continue;
            }

            students[i] = new Student(id, name, department, m1, m2, m3);
        }

        // Display all student results
        System.out.println("\n===== STUDENT ACADEMIC RESULTS =====");

        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
        }

        sc.close();
    }
}
