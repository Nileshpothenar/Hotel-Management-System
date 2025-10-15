package Controller;

import java.util.*;
import Model.Customer;
import Service.CustomerServiceImpl;
import Service.ICustomerService;

public class CustomerController {

    static Scanner sc = new Scanner(System.in);
    static ICustomerService customerService = new CustomerServiceImpl();

    public static void customerMenu() {
        while (true) {
            System.out.println("\n===== 👤 CUSTOMER MENU =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Delete Customer");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    viewAllCustomers();
                    break;
                case 3:
                    deleteCustomer();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addCustomer() {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Customer Phone: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(id, name, email, phone);
        boolean added = customerService.addCustomer(customer);
        if (added) System.out.println("Customer added successfully!");
        else System.out.println("Failed to add customer.");
    }

    private static void viewAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            System.out.println("\n--- List of Customers ---");
            for (Customer c : customers) {
                System.out.println(c);
            }
        }
    }

    private static void deleteCustomer() {
        System.out.print("Enter Customer ID to delete: ");
        int id = sc.nextInt();
        boolean deleted = customerService.deleteCustomer(id);
        if (deleted) System.out.println("Customer deleted successfully!");
        else System.out.println("Customer not found!");
    }
}
