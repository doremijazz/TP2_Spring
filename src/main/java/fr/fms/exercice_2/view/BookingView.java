package fr.fms.exercice_2.view;

import java.util.Scanner;

import org.springframework.stereotype.Component;

import fr.fms.exercice_2.business.BookingService;

@Component
public class BookingView {
    BookingService bookingService;
    Scanner scanner;

    public BookingView(BookingService bookingService, Scanner scanner) {
        this.bookingService = bookingService;
        this.scanner = scanner;
    }

    void displayBookingMenu() {
        System.out.println("=== Booking Menu ===");
        System.out.println("1. Display all bookings");
        System.out.println("2. Display booking details by ID");
        System.out.println("3. Create a new booking");
        System.out.println("4. Update booking details");
        System.out.println("5. Update booking time slot");
        System.out.println("6. Update booking room");
        System.out.println("7. Delete a booking");
        System.out.println("8. Exit");
    }

    void displayAllBookings() {
        System.out.println("=== All Bookings ===");
        System.out.printf("%-5s | %-10s | %-10s | %-10s | %-10s\n", "ID", "Room ID", "Date", "Start Time", "End Time");
        System.out.println("-".repeat(65));
        bookingService.findAll().forEach(System.out::println);
        System.out.println();
    }

    void displayBookingDetailsById() {
        System.out.print("Enter booking ID: ");
        Long id = scanner.nextLong();
        bookingService.findById(id).ifPresentOrElse(
            System.out::println,
            () -> System.out.println("Booking not found")
        );
    }

    void createBooking() {
        System.out.print("Enter room ID: ");
        Long roomId = scanner.nextLong();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String dateInput = scanner.next();
        System.out.print("Enter start time (HH:MM): ");
        String startTimeInput = scanner.next();
        System.out.print("Enter end time (HH:MM): ");
        String endTimeInput = scanner.next();

        try {
            bookingService.createBooking(
                roomId,
                java.time.LocalDate.parse(dateInput),
                java.time.LocalTime.parse(startTimeInput),
                java.time.LocalTime.parse(endTimeInput)
            );
            System.out.println("Booking created successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
        }
    }

    void deleteBooking() {
        System.out.print("Enter booking ID to delete: ");
        Long id = scanner.nextLong();
        if (bookingService.deleteIfExists(id)) {
            System.out.println("Booking deleted successfully.");
        } else {
            System.out.println("Booking not found.");
        }
    }

    void updateBooking() {
        System.out.print("Enter booking ID to update: ");
        Long id = scanner.nextLong();
        System.out.print("Enter new room ID: ");
        Long roomId = scanner.nextLong();
        System.out.print("Enter new date (YYYY-MM-DD): ");
        String dateInput = scanner.next();
        System.out.print("Enter new start time (HH:MM): ");
        String startTimeInput = scanner.next();
        System.out.print("Enter new end time (HH:MM): ");
        String endTimeInput = scanner.next();

        try {
            bookingService.update(
                id,
                roomId,
                java.time.LocalDate.parse(dateInput),
                java.time.LocalTime.parse(startTimeInput),
                java.time.LocalTime.parse(endTimeInput)
            );
            System.out.println("Booking updated successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
        }
    }

    void updateBookingTimeSlot() {
        System.out.print("Enter booking ID to update time slot: ");
        Long id = scanner.nextLong();
        System.out.print("Enter new date (YYYY-MM-DD): ");
        String dateInput = scanner.next();
        System.out.print("Enter new start time (HH:MM): ");
        String startTimeInput = scanner.next();
        System.out.print("Enter new end time (HH:MM): ");
        String endTimeInput = scanner.next();

        try {
            bookingService.upadateTimeSlot(
                id,
                java.time.LocalDate.parse(dateInput),
                java.time.LocalTime.parse(startTimeInput),
                java.time.LocalTime.parse(endTimeInput)
            );
            System.out.println("Booking time slot updated successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
        }
    }

    void updateBookingRoom() {
        System.out.print("Enter booking ID to update room: ");
        Long id = scanner.nextLong();
        System.out.print("Enter new room ID: ");
        Long roomId = scanner.nextLong();

        if (bookingService.updateRoom(id, roomId) != null) {
            System.out.println("Booking room updated successfully.");
        } else {
            System.out.println("Booking not found.");
        }
    }
    
}
