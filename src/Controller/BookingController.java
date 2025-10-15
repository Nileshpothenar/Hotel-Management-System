package Controller;

import java.time.LocalDate;
import java.util.*;
import Model.Booking;
import Service.BookingServiceImpl;
import Service.IBookingService;

public class BookingController {

    static Scanner sc = new Scanner(System.in);
    static IBookingService bookingService = new BookingServiceImpl();

    public static void bookingMenu() {
        while (true) {
            System.out.println("\n===== 🛎️ BOOKING MENU =====");
            System.out.println("1. Add Booking");
            System.out.println("2. View All Bookings");
            System.out.println("3. Delete Booking");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBooking();
                    break;
                case 2:
                    viewAllBookings();
                    break;
                case 3:
                    deleteBooking();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addBooking() {
        System.out.print("Enter Booking ID: ");
        int bookingId = sc.nextInt();
        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();
        System.out.print("Enter Room ID: ");
        int roomId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
        String in = sc.nextLine();
        System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
        String out = sc.nextLine();

        Booking booking = new Booking(bookingId, customerId, roomId, LocalDate.parse(in), LocalDate.parse(out));
        boolean added = bookingService.addBooking(booking);
        if (added) System.out.println("Booking added successfully!");
        else System.out.println("Failed to add booking.");
    }

    private static void viewAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            System.out.println("\n--- List of Bookings ---");
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }

    private static void deleteBooking() {
        System.out.print("Enter Booking ID to delete: ");
        int id = sc.nextInt();
        boolean deleted = bookingService.deleteBooking(id);
        if (deleted) System.out.println("Booking deleted successfully!");
        else System.out.println("Booking not found!");
    }
}
