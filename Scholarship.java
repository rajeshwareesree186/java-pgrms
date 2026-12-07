
import java.util.Scanner;

class Scholarship {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks percentage:");
        double marks = sc.nextDouble();

        System.out.println("Enter attendance percentage:");
        double attendance = sc.nextDouble();

        System.out.println("Enter family income:");
        double income = sc.nextDouble();

        if (marks < 0 || marks > 100 ||
            attendance < 0 || attendance > 100 || income < 0) {

            System.out.println("Invalid input");
        }
        else if (marks >= 80 && attendance >= 75 && income <= 250000) {

            System.out.println("Eligible for scholarship");
        }
        else {
            System.out.println("Not eligible for scholarship");
        }

        sc.close();
    }
}
