package fr.fms.exercice_2.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import fr.fms.exercice_2.entities.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long>{
    void deleteById(Long id);

    @Query("""
        SELECT r FROM Room r
        WHERE NOT EXISTS (
            SELECT b FROM Booking b
            WHERE b.room = r
            AND b.date = :date
            AND b.start_time < :end_time
            AND b.end_time > :start_time
        )
        """)
    List<Room> findAvailableRooms(
            @Param("date") LocalDate date,
            @Param("start_time") LocalTime start_time,
            @Param("end_time") LocalTime end_time);
}

