package Controller;

import java.util.Scanner;

public class HotelMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n======================================");
            System.out.println("      🏨 HOTEL MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Admin Module");
            System.out.println("2. Room Module");
            System.out.println("3. Customer Module");
            System.out.println("4. Booking Module");
            System.out.println("5. Billing Module");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    AdminController.adminMenu();
                    break;
                case 2:
                    RoomController.roomMenu();
                    break;
                case 3:
                    CustomerController.customerMenu();
                    break;
                case 4:
                    BookingController.bookingMenu();
                    break;
                case 5:
                    BillingController.billingMenu();
                    break;
                case 6:
                    System.out.println("Thank you for using Hotel Management System!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
