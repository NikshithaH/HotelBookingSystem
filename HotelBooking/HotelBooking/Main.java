package HotelBooking;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean loop = true;

        while (loop) {
            System.out.println("Choose an option:");
            System.out.println("1. Book Room");
            System.out.println("2. Cancel Booking");
            System.out.println("3. View Active Bookings");
            System.out.println("4. Show Availability");
            System.out.println("5. Exit");
            System.out.print("Selection: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("Enter Check-in time (hour): ");
                    int checkinTime = sc.nextInt();
                    System.out.print("Enter Check-out time (hour): ");
                    int checkoutTime = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Room Type (Type-1 or Type-2): ");
                    String roomType = sc.nextLine().trim();
                    System.out.println(HotelBooking.bookRoom(checkinTime, checkoutTime, roomType));
                }
                case 2 -> {
                    System.out.print("Enter Booking ID to cancel: ");
                    int bookingId = sc.nextInt();
                    sc.nextLine();
                    System.out.println(HotelBooking.cancelBooking(bookingId));
                }
                case 3 -> System.out.println(HotelBooking.listBookings());
                case 4 -> System.out.println(HotelBooking.listAvailability());
                case 5 -> {
                    System.out.println("Thank you for using the hotel booking system.");
                    loop = false;
                }
                default -> System.out.println("Invalid selection. Please enter a number between 1 and 5.");
            }

            System.out.println();
        }

        sc.close();
    }
}