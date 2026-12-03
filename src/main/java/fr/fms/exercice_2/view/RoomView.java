package fr.fms.exercice_2.view;

import java.util.Scanner;

import org.springframework.stereotype.Component;

import fr.fms.exercice_2.business.RoomService;
import fr.fms.exercice_2.entities.Room;

@Component
public class RoomView {

    private final RoomService roomService;
    private final Scanner scanner;

    public RoomView(RoomService roomService, Scanner scanner) {
        this.roomService = roomService;
        this.scanner =scanner;
    }

    public void displayMenu() {
        System.out.println("1. Display all rooms");
        System.out.println("2. Display room details by ID");
        System.out.println("3. Display available rooms");
        System.out.println("4. Create a new room");
        System.out.println("5. Update room details");
        System.out.println("6. Delete a room");
        System.out.println("7. Exit");
    }

    public void displayAllRooms() {
        System.out.println("=== All Rooms ===");
        System.out.printf("%-5s | %-10s | %-10s\n", "ID", "Name", "Capacity");
        System.out.println("-".repeat(65));
        roomService.findAll().forEach(System.out::println);
        System.out.println();
    }

    public void displayRoomDetailsById() {
        System.out.print("Enter room ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Consume the newline character
        roomService.findById(id).ifPresentOrElse(
            System.out::println,
            () -> System.out.println("Room not found")
        );
    }

    public void displayAvailableRooms() {
        System.out.print("Enter date (YYYY-MM-DD): ");
        String dateInput = scanner.next();
        System.out.print("Enter start time (HH:MM): ");
        String startTimeInput = scanner.next();
        System.out.print("Enter end time (HH:MM): ");
        String endTimeInput = scanner.next();

        try {
            roomService.findAvailableRooms(
                java.time.LocalDate.parse(dateInput),
                java.time.LocalTime.parse(startTimeInput),
                java.time.LocalTime.parse(endTimeInput)
            ).forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
        }
        scanner.nextLine(); // Consume the newline character
    }

    public void createRoom() {
        try {
            System.out.print("Enter room name: ");
            String name = scanner.nextLine();

            System.out.print("Enter room capacity: ");
            Long capacity = Long.parseLong(scanner.nextLine());

            roomService.createRoom(name, capacity);

            System.out.println("Room created successfully.");

            scanner.nextLine(); // Consume the newline character

        } catch (NumberFormatException e) {
            System.out.println("Invalid capacity: enter a number.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateRoom() {
        try {
            System.out.print("Enter room ID to update: ");
            Long id = Long.parseLong(scanner.nextLine());

            System.out.print("Enter new room name: ");
            String name = scanner.nextLine();

            System.out.print("Enter new room capacity: ");
            Long capacity = Long.parseLong(scanner.nextLine());
            scanner.nextLine(); // Consume the newline character

            Room updatedRoom = roomService.update(id, name, capacity);
            if (updatedRoom != null) {
                System.out.println("Room updated successfully.");
            } else {
                System.out.println("Room not found.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input: enter a number.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteRoom() {
        System.out.print("Enter room ID to delete: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Consume the newline character
        if (roomService.deleteIfExists(id)) {
            System.out.println("Room deleted successfully.");
        } else {
            System.out.println("Room not found.");
        }
    }
}
