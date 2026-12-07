
import java.util.Scanner;

public class Product1 {

    static class Product {

        private int productId;
        private String name;
        private double price;
        private int quantity;

        // Parameterized constructor
        Product(int productId, String name, double price, int quantity) {

            this.productId = productId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        // Calculate total price
        double calculateTotal() {
            return price * quantity;
        }

        // Calculate discount percentage
        double calculateDiscount() {

            if (quantity >= 10) {
                return 10;
            }
            else if (quantity >= 5) {
                return 5;
            }
            else {
                return 0;
            }
        }

        // Calculate discount amount
        double calculateDiscountAmount() {
            return calculateTotal() * calculateDiscount() / 100;
        }

        // Calculate final bill
        double calculateFinalAmount() {
            return calculateTotal() - calculateDiscountAmount();
        }

        // Display product bill
        void displayBill() {

            System.out.println("\n===== PRODUCT BILL =====");

            System.out.println("Product ID: " + productId);
            System.out.println("Product Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("Quantity: " + quantity);

            System.out.println("Total Price: " + calculateTotal());

            System.out.println("Discount: " + calculateDiscount() + "%");

            System.out.println("Discount Amount: " + calculateDiscountAmount());

            System.out.println("Final Amount: " + calculateFinalAmount());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of products:");
        int n = sc.nextInt();

        Product[] products = new Product[n];

        // Create multiple product objects
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Product ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Product Name:");
            String name = sc.nextLine();

            System.out.println("Enter Product Price:");
            double price = sc.nextDouble();

            System.out.println("Enter Quantity:");
            int quantity = sc.nextInt();

            if (price < 0 || quantity <= 0) {
                System.out.println("Invalid price or quantity");
                i--;
                continue;
            }

            products[i] = new Product(id, name, price, quantity);
        }

        // Generate individual product bills
        for (int i = 0; i < n; i++) {
            products[i].displayBill();
        }

        sc.close();
    }
}
