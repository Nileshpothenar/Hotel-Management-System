package Controller;

import java.util.*;
import Model.Room;
import Service.RoomServiceImpl;
import Service.IRoomService;

public class RoomController {

    static Scanner sc = new Scanner(System.in);
    static IRoomService roomService = new RoomServiceImpl();

    public static void roomMenu() {
        while (true) {
            System.out.println("\n===== 🏠 ROOM MENU =====");
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Delete Room");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addRoom();
                    break;
                case 2:
                    viewAllRooms();
                    break;
                case 3:
                    deleteRoom();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addRoom() {
        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Room Type (Single/Double/Deluxe): ");
        String type = sc.nextLine();
        System.out.print("Enter Room Price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Room Status (Available/Booked): ");
        String status = sc.nextLine();

        Room room = new Room(id, type, price, status);
        boolean added = roomService.addRoom(room);
        if (added) System.out.println("Room added successfully!");
        else System.out.println("Failed to add room.");
    }

    private static void viewAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
        } else {
            System.out.println("\n--- List of Rooms ---");
            for (Room r : rooms) {
                System.out.println(r);
            }
        }
    }

    private static void deleteRoom() {
        System.out.print("Enter Room ID to delete: ");
        int id = sc.nextInt();
        boolean deleted = roomService.deleteRoom(id);
        if (deleted) System.out.println("Room deleted successfully!");
        else System.out.println("Room not found!");
    }
}
