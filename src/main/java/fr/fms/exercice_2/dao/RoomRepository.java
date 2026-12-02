package fr.fms.exercice_2.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.exercice_2.entities.Room;

public interface RoomRepository extends JpaRepository<Room, Long>{
    void deleteById(Long id);
}
