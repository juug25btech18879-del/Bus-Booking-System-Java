import java.util.*;

class Ticket {
    String name;
    int seats;
    double price;

    Ticket(String name, int seats, double price) {
        this.name = name;
        this.seats = seats;
        this.price = price;
    }
}

public class BusBookingSystem {
    static ArrayList<Ticket> bookings = new ArrayList<>();
    static final int TOTAL_SEATS = 10;
    static final double PRICE_PER_SEAT = 100;
    static int availableSeats = TOTAL_SEATS;

    public static void bookTicket(Scanner sc) {
        System.out.print("Enter passenger name: ");
        String name = sc.next();

        System.out.print("Enter number of seats: ");
        int seats = sc.nextInt();

        if (seats > availableSeats) {
            System.out.println("Not enough seats available!");
            return;
        }

        double total = seats * PRICE_PER_SEAT;
        bookings.add(new Ticket(name, seats, total));

        availableSeats -= seats;

        System.out.println("Ticket booked successfully!");
    }

    public static void viewTickets() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Ticket t : bookings) {
            System.out.println("Name: " + t.name +
                    " | Seats: " + t.seats +
                    " | Price: " + t.price);
        }
    }

    public static void cancelTicket(Scanner sc) {
        System.out.print("Enter passenger name to cancel: ");
        String name = sc.next();

        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).name.equals(name)) {
                availableSeats += bookings.get(i).seats;
                bookings.remove(i);
                System.out.println("Ticket cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking not found!");
    }

    public static void showAvailableSeats() {
        System.out.println("Available Seats: " + availableSeats);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Available Seats");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bookTicket(sc);
                    break;
                case 2:
                    viewTickets();
                    break;
                case 3:
                    cancelTicket(sc);
                    break;
                case 4:
                    showAvailableSeats();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}