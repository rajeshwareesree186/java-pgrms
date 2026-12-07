
import java.util.Scanner;

class Electricity {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int total = 0;
        int highest = 0;
        int highestMonth = 0;

        for (int i = 1; i <= 6; i++) {

            System.out.println("Enter units for month " + i);
            int units = sc.nextInt();

            if (units < 0) {
                System.out.println("Invalid units");
                sc.close();
                return;
            }

            total = total + units;

            if (units > highest) {
                highest = units;
                highestMonth = i;
            }
        }

        double average = total / 6.0;

        System.out.println("Total Consumption: " + total);
        System.out.println("Average Consumption: " + average);
        System.out.println("Highest Consumption: " + highest);
        System.out.println("Highest Consumption Month: " + highestMonth);

        sc.close();
    }
}
