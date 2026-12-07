
import java.util.Scanner;

public class Mobile {

    static class MobileRecharge {

        private String mobileNumber;
        private String operator;
        private double rechargeAmount;
        private int validity;

        // Parameterized constructor
        MobileRecharge(String mobileNumber, String operator,
                       double rechargeAmount, int validity) {

            setMobileNumber(mobileNumber);
            this.operator = operator;
            setRechargeAmount(rechargeAmount);
            setValidity(validity);
        }

        // Validate mobile number
        void setMobileNumber(String mobileNumber) {

            if (mobileNumber.matches("[6-9][0-9]{9}")) {
                this.mobileNumber = mobileNumber;
            }
            else {
                throw new IllegalArgumentException("Invalid mobile number");
            }
        }

        // Set operator
        void setOperator(String operator) {
            this.operator = operator;
        }

        // Validate recharge amount
        void setRechargeAmount(double rechargeAmount) {

            if (rechargeAmount > 0) {
                this.rechargeAmount = rechargeAmount;
            }
            else {
                throw new IllegalArgumentException("Invalid recharge amount");
            }
        }

        // Validate validity
        void setValidity(int validity) {

            if (validity > 0) {
                this.validity = validity;
            }
            else {
                throw new IllegalArgumentException("Invalid validity");
            }
        }

        // Perform recharge
        void recharge(double amount) {

            if (amount <= 0) {
                System.out.println("Invalid recharge amount");
            }
            else {
                rechargeAmount = amount;
                System.out.println("Recharge successful!");
            }
        }

        // Display recharge confirmation
        void displayRecharge() {

            System.out.println("\n===== RECHARGE CONFIRMATION =====");

            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Operator: " + operator);
            System.out.println("Recharge Amount: " + rechargeAmount);
            System.out.println("Validity: " + validity + " days");

            System.out.println("Status: Recharge Successful");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Enter Mobile Number:");
            String number = sc.nextLine();

            System.out.println("Enter Operator:");
            String operator = sc.nextLine();

            System.out.println("Enter Recharge Amount:");
            double amount = sc.nextDouble();

            System.out.println("Enter Validity in Days:");
            int validity = sc.nextInt();

            // Create object
            MobileRecharge m = new MobileRecharge(
                number, operator, amount, validity
            );

            // Display recharge confirmation
            m.displayRecharge();

            // Recharge again
            System.out.println("\nDo you want another recharge? (1.Yes / 2.No)");
            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.println("Enter new recharge amount:");
                double newAmount = sc.nextDouble();

                m.recharge(newAmount);

                if (newAmount > 0) {
                    m.displayRecharge();
                }
            }

        }
        catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
