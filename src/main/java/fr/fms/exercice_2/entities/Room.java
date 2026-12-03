package fr.fms.exercice_2.entities;

import jakarta.persistence.Entity;

@Entity
public class Room {
    private Long id;
    private String name;
    private long capacity;

    public Room(Long id, String name, long capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
    }

    public Room() {
        //TODO Auto-generated constructor stub
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getCapacity() {
        return capacity;
    }

    public void setCapacity(long capacity) {
        this.capacity = capacity;
    }
}
