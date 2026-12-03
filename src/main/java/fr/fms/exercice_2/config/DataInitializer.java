package fr.fms.exercice_2.config;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Component;

import fr.fms.exercice_2.dao.RoomRepository;
import fr.fms.exercice_2.dao.BookingRepository;
import fr.fms.exercice_2.entities.Room;
import fr.fms.exercice_2.entities.Booking;

@Component
public class DataInitializer {

    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public DataInitializer(RoomRepository roomRepository,
                           BookingRepository bookingRepository) {
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
    }

    public void initData() {

        if (roomRepository.count() > 0) {
            return;
        }

        // Create rooms
        Room room1 = roomRepository.save(new Room("Room A", 10));
        Room room2 = roomRepository.save(new Room("Room B", 20));
        Room room3 = roomRepository.save(new Room("Room C", 30));
        Room room4 = roomRepository.save(new Room("Room D", 50));
        Room room5 = roomRepository.save(new Room("Room E", 100));

        // Create bookings
        bookingRepository.save(new Booking(
            room1,
            LocalDate.now(),
            LocalTime.of(9, 0),
            LocalTime.of(11, 0)
        ));

        bookingRepository.save(new Booking(
            room2,
            LocalDate.now(),
            LocalTime.of(10, 0),
            LocalTime.of(12, 0)
        ));

        bookingRepository.save(new Booking(
            room1,
            LocalDate.now(),
            LocalTime.of(14, 0),
            LocalTime.of(16, 0)
        ));

        System.out.println("Data initialized successfully.");
    }
}
