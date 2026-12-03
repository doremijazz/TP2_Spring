package fr.fms.exercice_2.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;

@Entity
public class Booking {
    private Long id;
    private Room room;
    private LocalDate date;
    private LocalTime start_time;
    private LocalTime end_time;

    public Booking(Long id, Room room, LocalDate date, LocalTime start_time, LocalTime end_time) {
        this.id = id;
        this.room = room;
        this.date = date;
        this.start_time = start_time;
        this.end_time = end_time;
    }

    public Booking() {
        //TODO Auto-generated constructor stub
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStart_time() {
        return start_time;
    }

    public void setStart_time(LocalTime start_time) {
        this.start_time = start_time;
    }

    public LocalTime getEnd_time() {
        return end_time;
    }

    public void setEnd_time(LocalTime end_time) {
        this.end_time = end_time;
    }
    
}
