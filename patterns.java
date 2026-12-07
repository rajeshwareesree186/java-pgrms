
import java.util.Scanner;

class Patterns {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Hollow Diamond Pattern");
        System.out.println("2. Number Hourglass Pattern");
        System.out.println("3. Alphabet Increasing Pattern");
        System.out.println("4. Inverted Floyd's Triangle");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:

                System.out.println("Enter number of rows:");
                int n1 = sc.nextInt();

                // Upper half
                for (int i = 1; i <= n1; i++) {

                    for (int j = 1; j <= n1 - i; j++) {
                        System.out.print(" ");
                    }

                    for (int j = 1; j <= 2 * i - 1; j++) {

                        if (j == 1 || j == 2 * i - 1) {
                            System.out.print("*");
                        }
                        else {
                            System.out.print(" ");
                        }
                    }

                    System.out.println();
                }

                // Lower half
                for (int i = n1 - 1; i >= 1; i--) {

                    for (int j = 1; j <= n1 - i; j++) {
                        System.out.print(" ");
                    }

                    for (int j = 1; j <= 2 * i - 1; j++) {

                        if (j == 1 || j == 2 * i - 1) {
                            System.out.print("*");
                        }
                        else {
                            System.out.print(" ");
                        }
                    }

                    System.out.println();
                }

                break;

            case 2:

                System.out.println("Enter number of rows:");
                int n2 = sc.nextInt();

                // Decreasing
                for (int i = n2; i >= 1; i--) {

                    for (int j = 1; j <= i; j++) {
                        System.out.print(j);
                    }

                    System.out.println();
                }

                // Increasing
                for (int i = 2; i <= n2; i++) {

                    for (int j = 1; j <= i; j++) {
                        System.out.print(j);
                    }

                    System.out.println();
                }

                break;

            case 3:

                System.out.println("Enter number of rows:");
                int n3 = sc.nextInt();

                for (int i = 1; i <= n3; i++) {

                    for (int j = 1; j <= i; j++) {

                        System.out.print((char)('A' + j - 1));
                    }

                    System.out.println();
                }

                break;

            case 4:

                System.out.println("Enter number of rows:");
                int n4 = sc.nextInt();

                int num = 1;

                // Calculate total numbers
                int total = n4 * (n4 + 1) / 2;

                for (int i = n4; i >= 1; i--) {

                    for (int j = 1; j <= i; j++) {

                        System.out.print(num + " ");
                        num++;
                    }

                    System.out.println();
                }

                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
