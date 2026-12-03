package fr.fms.exercice_2.business;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.fms.exercice_2.dao.BookingRepository;
import fr.fms.exercice_2.entities.Booking;
import fr.fms.exercice_2.dao.RoomRepository;
import fr.fms.exercice_2.entities.Room;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    public boolean deleteIfExists(Long id) {
        if (bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Booking update (Long id, Long roomId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            booking.setId(roomId);
            booking.setDate(date);
            booking.setStart_time(startTime);
            booking.setEnd_time(endTime);
            return bookingRepository.save(booking);
        }
        return null;
    }

    public Booking upadateTimeSlot(Long id, LocalDate date, LocalTime startTime, LocalTime endTime) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            booking.setDate(date);
            booking.setStart_time(startTime);
            booking.setEnd_time(endTime);
            return bookingRepository.save(booking);
        }
        return null;
    }

    public Booking updateRoom(Long id, Long roomId) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            booking.setId(roomId);
            return bookingRepository.save(booking);
        }
        return null;
    }

    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> findById(Long id) {
        return bookingRepository.findById(id);
    }
    }

    public void createBooking(Long roomId, LocalDate localDate, LocalTime localTime, LocalTime localTime2) {
        Room room = roomRepository.findById(roomId).orElseThrow(() -> new IllegalArgumentException("Room not found"));
        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setDate(localDate);
        booking.setStart_time(localTime);
        booking.setEnd_time(localTime2);
        bookingRepository.save(booking);
    }

    
}
