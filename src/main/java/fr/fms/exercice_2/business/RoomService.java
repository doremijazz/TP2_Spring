package fr.fms.exercice_2.business;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.fms.exercice_2.dao.RoomRepository;
import fr.fms.exercice_2.entities.Room;

@Service 
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    public boolean deleteIfExists(Long id) {
        if (roomRepository.existsById(id)) {
            roomRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Room update(Long id, String name, Long capacity) {
        Room room = roomRepository.findById(id).orElse(null);
        if (room != null) {
            room.setName(name);
            room.setCapacity(capacity);
            return roomRepository.save(room);
        }
        return null;
    }

    public List<Room> findAvailableRooms(
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime) {

        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException(
                "Start time must be before end time");
        }

        return roomRepository.findAvailableRooms(
                date, startTime, endTime);
    }

    public Optional<Room> findById(Long id) {
        return roomRepository.findById(id);
    }

    public void createRoom(String name, Long capacity) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Room name cannot be empty");
        }

        if (capacity == null || capacity <= 0) {
            throw new IllegalArgumentException(
                "Room capacity must be greater than zero");
        }

        Room room = new Room();
        room.setName(name);
        room.setCapacity(capacity);

        roomRepository.save(room);
    }
}
