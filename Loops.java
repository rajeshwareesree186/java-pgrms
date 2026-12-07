
import java.util.Scanner;

class Loops{

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("1. Number to Words");
        System.out.println("2. Repeated Number Pattern");
        System.out.println("3. Strong Numbers in a Range");
        System.out.println("4. Decimal to Binary");
        System.out.println("5. Number System Calculator");
        System.out.println("6. Next Palindrome");
        System.out.println("7. Count Special Digits");
        System.out.println("8. Arithmetic Progression");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                numberToWords();
                break;

            case 2:
                repeatedPattern();
                break;

            case 3:
                strongNumbers();
                break;

            case 4:
                binaryEquivalent();
                break;

            case 5:
                numberSystem();
                break;

            case 6:
                nextPalindrome();
                break;

            case 7:
                specialDigits();
                break;

            case 8:
                arithmeticProgression();
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }

    // 1. NUMBER TO WORDS

    static void numberToWords() {

        String[] ones = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };

        String[] teens = {
            "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
        };

        String[] tens = {
            "", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        System.out.println("Enter a three-digit number (0-999):");
        int num = sc.nextInt();

        if (num < 0 || num > 999) {
            System.out.println("Invalid number");
            return;
        }

        if (num == 0) {
            System.out.println("Zero");
            return;
        }

        int hundred = num / 100;
        int remainder = num % 100;

        if (hundred > 0) {
            System.out.print(ones[hundred] + " Hundred ");
        }

        if (remainder >= 10 && remainder <= 19) {
            System.out.print(teens[remainder - 10]);
        }
        else {
            int ten = remainder / 10;
            int one = remainder % 10;

            if (ten > 0) {
                System.out.print(tens[ten] + " ");
            }

            if (one > 0) {
                System.out.print(ones[one]);
            }
        }

        System.out.println();
    }

    // 2. REPEATED NUMBER PATTERN

    static void repeatedPattern() {

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Enter a positive number");
            return;
        }

        if (num == 0) {
            System.out.println(0);
            return;
        }

        int temp = num;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int divisor = 1;

        for (int i = 1; i < count; i++) {
            divisor = divisor * 10;
        }

        int position = 1;

        while (divisor > 0) {

            int digit = num / divisor;

            for (int i = 1; i <= position; i++) {
                System.out.print(digit);
            }

            System.out.print(" ");

            num = num % divisor;
            divisor = divisor / 10;
            position++;
        }

        System.out.println();
    }

    // 3. STRONG NUMBERS IN A RANGE

    static void strongNumbers() {

        System.out.println("Enter starting number:");
        int start = sc.nextInt();

        System.out.println("Enter ending number:");
        int end = sc.nextInt();

        if (start < 0 || end < start) {
            System.out.println("Invalid range");
            return;
        }

        System.out.println("Strong numbers:");

        for (int num = start; num <= end; num++) {

            int temp = num;
            int sum = 0;

            if (temp == 0) {
                sum = 1;
            }

            while (temp > 0) {

                int digit = temp % 10;
                int fact = 1;

                for (int i = 1; i <= digit; i++) {
                    fact = fact * i;
                }

                sum = sum + fact;
                temp = temp / 10;
            }

            if (sum == num) {
                System.out.print(num + " ");
            }
        }

        System.out.println();
    }

    // 4. DECIMAL TO BINARY

    static void binaryEquivalent() {

        System.out.println("Enter a positive decimal number:");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Invalid number");
            return;
        }

        if (num == 0) {
            System.out.println("Binary: 0");
            return;
        }

        int binary = 0;
        int place = 1;

        while (num > 0) {

            int remainder = num % 2;

            binary = binary + remainder * place;

            place = place * 10;

            num = num / 2;
        }

        System.out.println("Binary: " + binary);
    }

    // 5. NUMBER SYSTEM CALCULATOR

    static String convertBase(int num, int base) {

        String digits = "0123456789ABCDEF";
        String result = "";

        if (num == 0) {
            return "0";
        }

        while (num > 0) {

            int remainder = num % base;

            result = digits.charAt(remainder) + result;

            num = num / base;
        }

        return result;
    }

    static void numberSystem() {

        System.out.println("Enter a decimal number:");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Enter a non-negative number");
            return;
        }

        System.out.println("Binary: " + convertBase(num, 2));

        System.out.println("Octal: " + convertBase(num, 8));

        System.out.println("Hexadecimal: " + convertBase(num, 16));
    }

    // 6. NEXT PALINDROME

    static void nextPalindrome() {

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Enter a non-negative number");
            return;
        }

        long n = (long) num + 1;

        while (true) {

            long temp = n;
            long reverse = 0;

            while (temp > 0) {

                long digit = temp % 10;

                reverse = reverse * 10 + digit;

                temp = temp / 10;
            }

            if (n == reverse) {
                System.out.println("Next Palindrome: " + n);
                break;
            }

            n++;
        }
    }

    // 7. COUNT SPECIAL DIGITS

    static void specialDigits() {

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Enter a non-negative number");
            return;
        }

        int prime = 0;
        int even = 0;
        int odd = 0;

        if (num == 0) {
            even = 1;
        }

        while (num > 0) {

            int digit = num % 10;

            if (digit == 2 || digit == 3 ||
                digit == 5 || digit == 7) {
                prime++;
            }

            if (digit % 2 == 0) {
                even++;
            }
            else {
                odd++;
            }

            num = num / 10;
        }

        System.out.println("Prime digits: " + prime);
        System.out.println("Even digits: " + even);
        System.out.println("Odd digits: " + odd);
    }

    // 8. ARITHMETIC PROGRESSION

    static void arithmeticProgression() {

        System.out.println("Enter first term:");
        int first = sc.nextInt();

        System.out.println("Enter common difference:");
        int difference = sc.nextInt();

        System.out.println("Enter number of terms:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of terms");
            return;
        }

        long sum = 0;
        long term = first;

        System.out.println("Arithmetic Progression:");

        for (int i = 1; i <= n; i++) {

            System.out.print(term + " ");

            sum = sum + term;

            term = term + difference;
        }

        System.out.println();

        System.out.println("Sum: " + sum);
    }
}
