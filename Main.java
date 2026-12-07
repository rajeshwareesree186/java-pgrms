
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Student Rank List");
        System.out.println("2. Array Rotation");
        System.out.println("3. Majority Element");
        System.out.println("4. Matrix Transpose");
        System.out.println("5. Matrix Diagonal Analysis");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter number of students: ");
                int n1 = sc.nextInt();

                int[] marks = new int[n1];

                for (int i = 0; i < n1; i++) {
                    System.out.print("Enter marks: ");
                    marks[i] = sc.nextInt();
                }

                int[] rank = new int[n1];

                for (int i = 0; i < n1; i++) {
                    rank[i] = 1;

                    for (int j = 0; j < n1; j++) {
                        if (marks[j] > marks[i]) {
                            rank[i]++;
                        }
                    }
                }

                System.out.println("Student Marks and Ranks:");

                for (int i = 0; i < n1; i++) {
                    System.out.println(marks[i] + " - Rank " + rank[i]);
                }

                System.out.println("Top Three Students:");

                for (int r = 1; r <= 3 && r <= n1; r++) {
                    for (int i = 0; i < n1; i++) {
                        if (rank[i] == r) {
                            System.out.println(marks[i]);
                        }
                    }
                }
                break;

            case 2:
                System.out.print("Enter array size: ");
                int n2 = sc.nextInt();

                int[] arr = new int[n2];

                for (int i = 0; i < n2; i++) {
                    arr[i] = sc.nextInt();
                }

                System.out.print("Enter K: ");
                int k = sc.nextInt();

                if (n2 > 0) {
                    k = k % n2;

                    for (int i = 0; i < k; i++) {
                        int first = arr[0];

                        for (int j = 0; j < n2 - 1; j++) {
                            arr[j] = arr[j + 1];
                        }

                        arr[n2 - 1] = first;
                    }
                }

                System.out.println("Rotated Array:");

                for (int i = 0; i < n2; i++) {
                    System.out.print(arr[i] + " ");
                }
                break;

            case 3:
                System.out.print("Enter array size: ");
                int n3 = sc.nextInt();

                int[] a = new int[n3];

                for (int i = 0; i < n3; i++) {
                    a[i] = sc.nextInt();
                }

                int candidate = 0;
                int count = 0;

                for (int i = 0; i < n3; i++) {
                    if (count == 0) {
                        candidate = a[i];
                    }

                    if (a[i] == candidate) {
                        count++;
                    } else {
                        count--;
                    }
                }

                count = 0;

                for (int i = 0; i < n3; i++) {
                    if (a[i] == candidate) {
                        count++;
                    }
                }

                if (count > n3 / 2) {
                    System.out.println("Majority Element: " + candidate);
                } else {
                    System.out.println("No Majority Element");
                }
                break;

            case 4:
                System.out.print("Enter rows: ");
                int rows = sc.nextInt();

                System.out.print("Enter columns: ");
                int cols = sc.nextInt();

                int[][] matrix = new int[rows][cols];

                System.out.println("Enter matrix elements:");

                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        matrix[i][j] = sc.nextInt();
                    }
                }

                System.out.println("Transpose:");

                for (int i = 0; i < cols; i++) {
                    for (int j = 0; j < rows; j++) {
                        System.out.print(matrix[j][i] + " ");
                    }
                    System.out.println();
                }
                break;

            case 5:
                System.out.print("Enter matrix size: ");
                int n5 = sc.nextInt();

                int[][] mat = new int[n5][n5];

                System.out.println("Enter matrix elements:");

                for (int i = 0; i < n5; i++) {
                    for (int j = 0; j < n5; j++) {
                        mat[i][j] = sc.nextInt();
                    }
                }

                int primary = 0;
                int secondary = 0;

                for (int i = 0; i < n5; i++) {
                    primary += mat[i][i];
                    secondary += mat[i][n5 - 1 - i];
                }

                System.out.println("Primary Diagonal Sum: " + primary);
                System.out.println("Secondary Diagonal Sum: " + secondary);

                if (primary > secondary) {
                    System.out.println("Primary diagonal has larger sum");
                } else if (secondary > primary) {
                    System.out.println("Secondary diagonal has larger sum");
                } else {
                    System.out.println("Both diagonals have equal sum");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
