
import java.util.Scanner;

public class BankAccount1 {

    static class BankAccount {

        private long accountNumber;
        private String accountHolderName;
        private double balance;

        // Parameterized constructor
        BankAccount(long accountNumber, String accountHolderName, double balance) {
            this.accountNumber = accountNumber;
            this.accountHolderName = accountHolderName;
            this.balance = balance;
        }

        // Deposit method
        void deposit(double amount) {

            if (amount > 0) {
                balance = balance + amount;
                System.out.println("Amount deposited successfully");
            }
            else {
                System.out.println("Invalid deposit amount");
            }
        }

        // Withdraw method
        void withdraw(double amount) {

            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount");
            }
            else if (amount > balance) {
                System.out.println("Insufficient balance");
            }
            else {
                balance = balance - amount;
                System.out.println("Amount withdrawn successfully");
            }
        }

        // Display balance method
        void displayBalance() {

            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Available Balance: " + balance);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of accounts:");
        int n = sc.nextInt();

        BankAccount[] accounts = new BankAccount[n];

        // Creating multiple bank accounts
        for (int i = 0; i < n; i++) {

            System.out.println("Enter Account Number:");
            long acc = sc.nextLong();
            sc.nextLine();

            System.out.println("Enter Account Holder Name:");
            String name = sc.nextLine();

            System.out.println("Enter Initial Balance:");
            double balance = sc.nextDouble();

            accounts[i] = new BankAccount(acc, name, balance);
        }

        while (true) {

            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            if (choice == 4) {
                System.out.println("Thank you!");
                break;
            }

            System.out.println("Enter Account Number:");
            long accNo = sc.nextLong();

            BankAccount selected = null;

            for (int i = 0; i < n; i++) {

                if (accounts[i] != null &&
                    accounts[i].accountNumber == accNo) {

                    selected = accounts[i];
                    break;
                }
            }

            if (selected == null) {
                System.out.println("Account not found");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("Enter deposit amount:");
                    double depositAmount = sc.nextDouble();
                    selected.deposit(depositAmount);
                    break;

                case 2:
                    System.out.println("Enter withdrawal amount:");
                    double withdrawAmount = sc.nextDouble();
                    selected.withdraw(withdrawAmount);
                    break;

                case 3:
                    selected.displayBalance();
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
