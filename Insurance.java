
import java.util.Scanner;

class Insurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter vehicle type (Bike/Car/Truck):");
        String type = sc.next();

        System.out.println("Enter vehicle age:");
        int age = sc.nextInt();

        System.out.println("Enter engine capacity:");
        int cc = sc.nextInt();

        double premium = 0;

        if (age < 0 || cc <= 0) {
            System.out.println("Invalid input");
        }
        else {

            if (type.equalsIgnoreCase("Bike")) {
                premium = 2000;
            }
            else if (type.equalsIgnoreCase("Car")) {
                premium = 5000;
            }
            else if (type.equalsIgnoreCase("Truck")) {
                premium = 10000;
            }
            else {
                System.out.println("Invalid vehicle type");
                sc.close();
                return;
            }

            if (age > 5) {
                premium = premium + (premium * 0.20);
            }

            if (cc > 1500) {
                premium = premium + (premium * 0.30);
            }

            System.out.println("Insurance Premium: " + premium);
        }

        sc.close();
    }
}
