package Controller;

import java.util.*;
import Model.Admin;
import Service.AdminServiceImpl;
import Service.IAdminService;

public class AdminController {

    static Scanner sc = new Scanner(System.in);
    static IAdminService adminService = new AdminServiceImpl();

    public static void adminMenu() {

        while (true) {
            System.out.println("\n===== 🏨 ADMIN MENU =====");
            System.out.println("1. Add Admin");
            System.out.println("2. View All Admins");
            System.out.println("3. Delete Admin");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addAdmin();
                    break;
                case 2:
                    viewAllAdmins();
                    break;
                case 3:
                    deleteAdmin();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addAdmin() {
        System.out.print("Enter Admin ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Admin Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Admin Email: ");
        String email = sc.nextLine();

        Admin admin = new Admin(id, name, email);
        boolean added = adminService.addAdmin(admin);
        if (added) {
            System.out.println("Admin added successfully!");
        } else {
            System.out.println("Failed to add admin.");
        }
    }

    private static void viewAllAdmins() {
        List<Admin> admins = adminService.getAllAdmins();
        if (admins.isEmpty()) {
            System.out.println("No admins found.");
        } else {
            System.out.println("\n--- List of Admins ---");
            for (Admin a : admins) {
                System.out.println(a);
            }
        }
    }

    private static void deleteAdmin() {
        System.out.print("Enter Admin ID to delete: ");
        int id = sc.nextInt();
        boolean deleted = adminService.deleteAdmin(id);
        if (deleted) {
            System.out.println("Admin deleted successfully!");
        } else {
            System.out.println("Admin not found!");
        }
    }
}
