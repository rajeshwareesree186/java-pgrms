
import java.util.*;

public class Str {

    static Scanner sc = new Scanner(System.in);

    // 1. EMAIL VALIDATOR

    static void emailValidator() {

        System.out.println("Enter email:");
        String email = sc.nextLine();

        if (email.contains(" ")) {
            System.out.println("Invalid Email");
        }
        else if (!email.contains("@")) {
            System.out.println("Invalid Email");
        }
        else {
            int at = email.indexOf("@");

            String username = email.substring(0, at);
            String domain = email.substring(at + 1);

            if (username.isEmpty() ||
                !domain.contains(".") ||
                domain.startsWith(".") ||
                domain.endsWith(".") ||
                domain.lastIndexOf(".") < 1 ||
                domain.length() - domain.lastIndexOf(".") < 3 ||
                domain.contains("@")) {

                System.out.println("Invalid Email");
            }
            else {
                System.out.println("Valid Email");
            }
        }
    }


    // 2. LIBRARY MANAGEMENT USING OOPS

    static class Book {

        private int id;
        private String name;
        private String author;
        private boolean issued;

        Book(int id, String name, String author) {
            this.id = id;
            this.name = name;
            this.author = author;
            this.issued = false;
        }

        void issueBook() {
            if (!issued) {
                issued = true;
                System.out.println("Book issued successfully");
            }
            else {
                System.out.println("Book already issued");
            }
        }

        void returnBook() {
            if (issued) {
                issued = false;
                System.out.println("Book returned successfully");
            }
            else {
                System.out.println("Book was not issued");
            }
        }

        void displayBook() {
            System.out.println("Book ID: " + id);
            System.out.println("Book Name: " + name);
            System.out.println("Author: " + author);
            System.out.println("Issued: " + issued);
        }
    }


    // 3. STUDENT RECORD MANAGEMENT USING COLLECTIONS

    static ArrayList<String> studentList = new ArrayList<>();
    static HashMap<Integer, String> students = new HashMap<>();

    static void addStudent() {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        if (students.containsKey(id)) {
            System.out.println("Student ID already exists");
        }
        else {
            students.put(id, name);
            studentList.add(name);
            System.out.println("Student added successfully");
        }
    }

    static void searchStudent() {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        if (students.containsKey(id)) {
            System.out.println("Student Name: " + students.get(id));
        }
        else {
            System.out.println("Student not found");
        }
    }

    static void updateStudent() {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        sc.nextLine();

        if (students.containsKey(id)) {

            System.out.println("Enter New Name:");
            String name = sc.nextLine();

            String oldName = students.put(id, name);

            studentList.remove(oldName);
            studentList.add(name);

            System.out.println("Student updated successfully");
        }
        else {
            System.out.println("Student not found");
        }
    }

    static void deleteStudent() {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        if (students.containsKey(id)) {

            String name = students.remove(id);
            studentList.remove(name);

            System.out.println("Student deleted successfully");
        }
        else {
            System.out.println("Student not found");
        }
    }

    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records");
        }
        else {
            for (Map.Entry<Integer, String> entry : students.entrySet()) {
                System.out.println("ID: " + entry.getKey()
                        + " Name: " + entry.getValue());
            }
        }
    }


    // MAIN METHOD

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n1. Email Validator");
            System.out.println("2. Library Management");
            System.out.println("3. Student Management");
            System.out.println("4. Exit");

            System.out.println("Enter choice:");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    emailValidator();
                    break;

                case 2:

                    System.out.println("Enter Book ID:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Book Name:");
                    String name = sc.nextLine();

                    System.out.println("Enter Author:");
                    String author = sc.nextLine();

                    Book b = new Book(id, name, author);

                    while (true) {

                        System.out.println("\n1. Issue Book");
                        System.out.println("2. Return Book");
                        System.out.println("3. Display Book");
                        System.out.println("4. Back to Main Menu");

                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1:
                                b.issueBook();
                                break;

                            case 2:
                                b.returnBook();
                                break;

                            case 3:
                                b.displayBook();
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }

                        if (ch == 4) {
                            break;
                        }
                    }
                    break;

                case 3:

                    while (true) {

                        System.out.println("\n1. Add Student");
                        System.out.println("2. Search Student");
                        System.out.println("3. Update Student");
                        System.out.println("4. Delete Student");
                        System.out.println("5. Display Students");
                        System.out.println("6. Back to Main Menu");

                        int ch = sc.nextInt();

                        switch (ch) {

                            case 1:
                                addStudent();
                                break;

                            case 2:
                                searchStudent();
                                break;

                            case 3:
                                updateStudent();
                                break;

                            case 4:
                                deleteStudent();
                                break;

                            case 5:
                                displayStudents();
                                break;

                            case 6:
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }

                        if (ch == 6) {
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.println("Program ended");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
