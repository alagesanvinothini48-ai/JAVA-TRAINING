
import java.util.Scanner;

public class TrainBooking {

    static Scanner sc = new Scanner(System.in);

    static String name;
    static int age;
    static String from;
    static String to;
    static int tickets;
    static int total;

    // Method 1: Get passenger details
    static void passengerDetails() {
        System.out.print("Enter Passenger Name: ");
        name = sc.nextLine();

        System.out.print("Enter Age: ");
        age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter From Place: ");
        from = sc.nextLine();

        System.out.print("Enter To Place: ");
        to = sc.nextLine();
    }

    // Method 2: Book ticket
    static void bookTicket() {
        System.out.print("Enter Number of Tickets: ");
        tickets = sc.nextInt();

        int price = 150;

        total = tickets * price;

        System.out.println("Tickets Booked Successfully!");
    }

    // Method 3: Display ticket
    static void displayTicket() {
        System.out.println("\n----- TRAIN TICKET -----");
        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("From: " + from);
        System.out.println("To: " + to);
        System.out.println("Tickets: " + tickets);
        System.out.println("Price per Ticket: Rs.150");
        System.out.println("Total Amount: Rs." + total);
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {

        System.out.println("WELCOME TO TRAIN BOOKING");

        passengerDetails();

        bookTicket();

        displayTicket();

        System.out.println("Thank You!");
    }
}
