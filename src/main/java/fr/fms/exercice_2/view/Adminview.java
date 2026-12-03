package fr.fms.exercice_2.view;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import fr.fms.exercice_2.config.DataInitializer;

@Component
public class AdminView implements CommandLineRunner {

    private final RoomView roomView;
    private final BookingView bookingView;
    private final Scanner scanner;
    private final DataInitializer dataInitializer;

    public AdminView(RoomView roomView,
                     BookingView bookingView,
                     Scanner scanner,
                     DataInitializer dataInitializer) {

        this.roomView = roomView;
        this.bookingView = bookingView;
        this.scanner = scanner;
        this.dataInitializer = dataInitializer;
    }

    public void displayMenu() {
        System.out.println("\n=== Admin Menu ===");
        System.out.println("1. Manage Rooms");
        System.out.println("2. Manage Bookings");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    @Override
    public void run(String... args) {

        dataInitializer.initData();

        boolean exit = false;

        while (!exit) {
            displayMenu();

            switch (scanner.nextLine()) {
                case "1":
                    manageRooms();
                    break;

                case "2":
                    manageBookings();
                    break;

                case "3":
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.println("Goodbye!");
    }

    private void manageRooms() {

        boolean exit = false;

        while (!exit) {
            roomView.displayMenu();
            System.out.print("Enter your choice: ");

            switch (scanner.nextLine()) {
                case "1":
                    roomView.displayAllRooms();
                    break;

                case "2":
                    roomView.displayRoomDetailsById();
                    break;

                case "3":
                    roomView.displayAvailableRooms();
                    break;

                case "4":
                    roomView.createRoom();
                    break;

                case "5":
                    roomView.updateRoom();
                    break;

                case "6":
                    roomView.deleteRoom();
                    break;

                case "7":
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void manageBookings() {

        boolean exit = false;

        while (!exit) {
            bookingView.displayBookingMenu();
            System.out.print("Enter your choice: ");

            switch (scanner.nextLine()) {
                case "1":
                    bookingView.displayAllBookings();
                    break;

                case "2":
                    bookingView.displayBookingDetailsById();
                    break;

                case "3":
                    bookingView.createBooking();
                    break;

                case "4":
                    bookingView.updateBooking();
                    break;

                case "5":
                    bookingView.updateBookingTimeSlot();
                    break;

                case "6":
                    bookingView.updateBookingRoom();
                    break;

                case "7":
                    bookingView.deleteBooking();
                    break;

                case "8":
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
