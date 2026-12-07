
import java.util.Scanner;

class TrainFare {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter passenger age:");
        int age = sc.nextInt();

        System.out.println("Enter distance:");
        double distance = sc.nextDouble();

        System.out.println("Enter class (General/Sleeper/AC):");
        String type = sc.next();

        double rate = 0;

        if (type.equalsIgnoreCase("General")) {
            rate = 1;
        }
        else if (type.equalsIgnoreCase("Sleeper")) {
            rate = 2;
        }
        else if (type.equalsIgnoreCase("AC")) {
            rate = 3;
        }
        else {
            System.out.println("Invalid class");
            sc.close();
            return;
        }

        if (age < 0 || distance <= 0) {
            System.out.println("Invalid input");
        }
        else {

            double fare = distance * rate;

            if (age < 5) {
                fare = 0;
            }
            else if (age <= 12) {
                fare = fare * 0.5;
            }

            System.out.println("Ticket Fare: " + fare);
        }

        sc.close();
    }
}
