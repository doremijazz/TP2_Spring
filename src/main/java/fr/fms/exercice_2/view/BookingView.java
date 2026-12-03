package fr.fms.exercice_2.view;

import java.util.Scanner;

import org.springframework.stereotype.Component;

import fr.fms.exercice_2.business.BookingService;

@Component
public class BookingView {
    BookingService bookingService;
    Scanner scanner;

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
    
}
