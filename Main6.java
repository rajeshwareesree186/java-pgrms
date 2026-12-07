
import java.util.Scanner;

class Payment {

    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing payment...");
    }
}

class UPIPayment extends Payment {

    String upiId;

    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- UPI Payment ---");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: " + amount);
        System.out.println("UPI Payment Successful!");
    }
}

class CardPayment extends Payment {

    String cardNumber;
    String cardHolderName;

    CardPayment(double amount, String cardNumber, String cardHolderName) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- Card Payment ---");
        System.out.println("Card Holder: " + cardHolderName);
        System.out.println("Card Number: XXXX-XXXX-XXXX-" +
                cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Amount: " + amount);
        System.out.println("Card Payment Successful!");
    }
}

class NetBankingPayment extends Payment {

    String bankName;
    String accountNumber;

    NetBankingPayment(double amount, String bankName, String accountNumber) {
        super(amount);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- Net Banking Payment ---");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: XXXX" +
                accountNumber.substring(accountNumber.length() - 4));
        System.out.println("Amount: " + amount);
        System.out.println("Net Banking Payment Successful!");
    }
}

public class Main6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Choose Payment Method: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
            sc.close();
            return;
        }

        Payment payment;

        switch (choice) {

            case 1:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();

                payment = new UPIPayment(amount, upiId);
                payment.processPayment();
                break;

            case 2:
                System.out.print("Enter Card Number: ");
                String cardNumber = sc.nextLine();

                System.out.print("Enter Card Holder Name: ");
                String cardHolder = sc.nextLine();

                if (!cardNumber.matches("[0-9]{16}")) {
                    System.out.println("Invalid card number!");
                    break;
                }

                payment = new CardPayment(amount, cardNumber, cardHolder);
                payment.processPayment();
                break;

            case 3:
                System.out.print("Enter Bank Name: ");
                String bankName = sc.nextLine();

                System.out.print("Enter Account Number: ");
                String accountNumber = sc.nextLine();

                if (!accountNumber.matches("[0-9]{9,18}")) {
                    System.out.println("Invalid account number!");
                    break;
                }

                payment = new NetBankingPayment(
                    amount, bankName, accountNumber
                );

                payment.processPayment();
                break;

            default:
                System.out.println("Invalid payment choice!");
        }

        sc.close();
    }
}
