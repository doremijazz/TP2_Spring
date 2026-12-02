package fr.fms.exercice_2.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.exercice_2.entities.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Long findByRoomId(Long roomId);
    void deleteById(Long id);
}
