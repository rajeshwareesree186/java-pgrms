
import java.util.Scanner;

public class Digital {

    static class DigitalWallet {

        private int userId;
        private String username;
        private double walletBalance;

        // Parameterized constructor
        DigitalWallet(int userId, String username, double walletBalance) {

            this.userId = userId;
            this.username = username;
            this.walletBalance = walletBalance;
        }

        // Add money
        void addMoney(double amount) {

            if (amount <= 0) {
                System.out.println("Invalid amount");
            }
            else {
                walletBalance = walletBalance + amount;

                System.out.println("Money added successfully");
                System.out.println("Added Amount: " + amount);
                System.out.println("Wallet Balance: " + walletBalance);
            }
        }

        // Make payment
        void makePayment(double amount) {

            if (amount <= 0) {
                System.out.println("Invalid payment amount");
            }
            else if (amount > walletBalance) {
                System.out.println("Insufficient wallet balance");
            }
            else {
                walletBalance = walletBalance - amount;

                System.out.println("Payment successful");
                System.out.println("Paid Amount: " + amount);
                System.out.println("Remaining Balance: " + walletBalance);
            }
        }

        // Display wallet details
        void displayWallet() {

            System.out.println("\n===== WALLET DETAILS =====");

            System.out.println("User ID: " + userId);
            System.out.println("Username: " + username);
            System.out.println("Wallet Balance: " + walletBalance);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter User ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Username:");
        String name = sc.nextLine();

        System.out.println("Enter Initial Wallet Balance:");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid initial balance");
            sc.close();
            return;
        }

        // Create wallet object
        DigitalWallet wallet = new DigitalWallet(id, name, balance);

        while (true) {

            System.out.println("\n===== DIGITAL WALLET =====");

            System.out.println("1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. Display Wallet");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter amount to add:");
                    double add = sc.nextDouble();

                    wallet.addMoney(add);
                    break;

                case 2:

                    System.out.println("Enter payment amount:");
                    double payment = sc.nextDouble();

                    wallet.makePayment(payment);
                    break;

                case 3:

                    wallet.displayWallet();
                    break;

                case 4:

                    System.out.println("Thank you for using Digital Wallet");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice");
            }
        }
    }
}
