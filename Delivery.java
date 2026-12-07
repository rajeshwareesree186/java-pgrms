
import java.util.Scanner;

class Delivery {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter order amount:");
        double amount = sc.nextDouble();

        System.out.println("Enter delivery distance:");
        double distance = sc.nextDouble();

        System.out.println("Are you a member? (yes/no)");
        String member = sc.next();

        double charge = 0;

        if (amount < 0 || distance < 0) {
            System.out.println("Invalid input");
        }
        else if (amount >= 1000) {
            charge = 0;
        }
        else if (member.equalsIgnoreCase("yes")) {
            charge = 20;
        }
        else if (member.equalsIgnoreCase("no")) {

            if (distance <= 5) {
                charge = 30;
            }
            else {
                charge = 50;
            }
        }
        else {
            System.out.println("Invalid membership status");
            sc.close();
            return;
        }

        if (amount >= 0 && distance >= 0) {
            System.out.println("Delivery Charge: " + charge);
            System.out.println("Total Amount: " + (amount + charge));
        }

        sc.close();
    }
}
