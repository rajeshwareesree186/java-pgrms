
import java.util.Scanner;

public class Movie1 {

    static class Movie {

        private String movieName;
        private double ticketPrice;
        private int availableSeats;
        private int bookedSeats;

        // Parameterized constructor
        Movie(String movieName, double ticketPrice, int availableSeats) {

            this.movieName = movieName;
            this.ticketPrice = ticketPrice;
            this.availableSeats = availableSeats;
            this.bookedSeats = 0;
        }

        // Book tickets
        void bookTickets(int seats) {

            if (seats <= 0) {
                System.out.println("Invalid number of tickets");
            }
            else if (seats > availableSeats) {
                System.out.println("Not enough seats available");
            }
            else {
                bookedSeats = bookedSeats + seats;
                availableSeats = availableSeats - seats;

                System.out.println("Tickets booked successfully");
                System.out.println("Total Amount: " + (seats * ticketPrice));
            }
        }

        // Cancel tickets
        void cancelTickets(int seats) {

            if (seats <= 0) {
                System.out.println("Invalid number of tickets");
            }
            else if (seats > bookedSeats) {
                System.out.println("Cannot cancel more tickets than booked");
            }
            else {
                bookedSeats = bookedSeats - seats;
                availableSeats = availableSeats + seats;

                System.out.println("Tickets cancelled successfully");
            }
        }

        // Display available seats
        void displaySeats() {

            System.out.println("\n===== MOVIE DETAILS =====");

            System.out.println("Movie Name: " + movieName);
            System.out.println("Ticket Price: " + ticketPrice);
            System.out.println("Available Seats: " + availableSeats);
            System.out.println("Booked Seats: " + bookedSeats);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Movie Name:");
        String name = sc.nextLine();

        System.out.println("Enter Ticket Price:");
        double price = sc.nextDouble();

        System.out.println("Enter Total Seats:");
        int totalSeats = sc.nextInt();

        if (price <= 0 || totalSeats <= 0) {
            System.out.println("Invalid movie details");
            sc.close();
            return;
        }

        Movie m = new Movie(name, price, totalSeats);

        while (true) {

            System.out.println("\n===== MOVIE TICKET BOOKING =====");

            System.out.println("1. Book Tickets");
            System.out.println("2. Cancel Tickets");
            System.out.println("3. Display Available Seats");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter number of tickets:");
                    int book = sc.nextInt();

                    m.bookTickets(book);
                    break;

                case 2:
                    System.out.println("Enter number of tickets to cancel:");
                    int cancel = sc.nextInt();

                    m.cancelTickets(cancel);
                    break;

                case 3:
                    m.displaySeats();
                    break;

                case 4:
                    System.out.println("Thank you for booking!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
