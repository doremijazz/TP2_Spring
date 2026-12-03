package fr.fms.exercice_2.business;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Service;

import fr.fms.exercice_2.dao.BookingRepository;
import fr.fms.exercice_2.entities.Booking;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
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

    
}
