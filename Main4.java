
class Calculator {

    // Add two integers
    int add(int a, int b) {
        return a + b;
    }

    // Add three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Add two doubles
    double add(double a, double b) {
        return a + b;
    }

    // Add two numbers with different data types
    double add(int a, double b) {
        return a + b;
    }

    // Multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }

    // Multiply three integers
    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Multiply two doubles
    double multiply(double a, double b) {
        return a * b;
    }

    // Multiply different data types
    double multiply(int a, double b) {
        return a * b;
    }
}

public class Main4 {
    public static void main(String[] args) {

        Calculator cal = new Calculator();

        System.out.println("Addition Results:");

        System.out.println("Two Integers: " + cal.add(10, 20));

        System.out.println("Three Integers: " + cal.add(10, 20, 30));

        System.out.println("Two Doubles: " + cal.add(10.5, 20.5));

        System.out.println("Different Data Types: " + cal.add(10, 20.5));

        System.out.println("\nMultiplication Results:");

        System.out.println("Two Integers: " + cal.multiply(5, 4));

        System.out.println("Three Integers: " + cal.multiply(2, 3, 4));

        System.out.println("Two Doubles: " + cal.multiply(2.5, 4.0));

        System.out.println("Different Data Types: " + cal.multiply(5, 2.5));
    }
}
