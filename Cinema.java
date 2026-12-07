
import java.util.Scanner;

class Cinema {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter movie type (2D/3D):");
        String movie = sc.next();

        System.out.println("Enter seat category (Silver/Gold/Platinum):");
        String seat = sc.next();

        System.out.println("Enter number of tickets:");
        int tickets = sc.nextInt();

        int moviePrice = 0;
        int seatPrice = 0;

        switch (movie.toUpperCase()) {

            case "2D":
                moviePrice = 150;
                break;

            case "3D":
                moviePrice = 250;
                break;

            default:
                System.out.println("Invalid movie type");
                sc.close();
                return;
        }

        switch (seat.toLowerCase()) {

            case "silver":
                seatPrice = 100;
                break;

            case "gold":
                seatPrice = 200;
                break;

            case "platinum":
                seatPrice = 300;
                break;

            default:
                System.out.println("Invalid seat category");
                sc.close();
                return;
        }

        if (tickets <= 0) {
            System.out.println("Invalid ticket count");
        }
        else {

            int total = (moviePrice + seatPrice) * tickets;

            System.out.println("Total Ticket Cost: " + total);
        }

        sc.close();
    }
}
