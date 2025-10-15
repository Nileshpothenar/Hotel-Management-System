package Controller;

import java.util.*;
import Model.Billing;
import Service.BillingServiceImpl;
import Service.IBillingService;

public class BillingController {

    static Scanner sc = new Scanner(System.in);
    static IBillingService billService = new BillingServiceImpl();

    public static void billingMenu() {
        while (true) {
            System.out.println("\n===== 💳 BILLING MENU =====");
            System.out.println("1. Generate Bill");
            System.out.println("2. View All Bills");
            System.out.println("3. Delete Bill");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    generateBill();
                    break;
                case 2:
                    viewAllBills();
                    break;
                case 3:
                    deleteBill();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void generateBill() {
        System.out.print("Enter Bill ID: ");
        int billId = sc.nextInt();
        System.out.print("Enter Booking ID: ");
        int bookingId = sc.nextInt();
        System.out.print("Enter Room Charge: ");
        double roomCharge = sc.nextDouble();

        double tax = roomCharge * 0.12;  // 12% tax
        double totalAmount = roomCharge + tax;

        Billing bill = new Billing(billId, bookingId, roomCharge, tax, totalAmount);
        boolean added = billService.addBill(bill);

        if (added) {
            System.out.println("✅ Bill generated successfully!");
            System.out.println("Total Amount (with tax): " + totalAmount);
        } else {
            System.out.println("❌ Failed to generate bill.");
        }
    }

    private static void viewAllBills() {
        List<Billing> bills = billService.getAllBills();
        if (bills.isEmpty()) {
            System.out.println("No bills found.");
        } else {
            System.out.println("\n--- List of Bills ---");
            for (Billing b : bills) {
                System.out.println(b);
            }
        }
    }

    private static void deleteBill() {
        System.out.print("Enter Bill ID to delete: ");
        int id = sc.nextInt();
        boolean deleted = billService.deleteBill(id);
        if (deleted) System.out.println("Bill deleted successfully!");
        else System.out.println("Bill not found!");
    }
}
