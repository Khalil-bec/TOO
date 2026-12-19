package Mobility.domain;

import java.util.ArrayList;
import java.util.List;

public class Station {
    private final String name;
    private final int capacity;
    private final List<Bike> bikes;

    // constructeur : une station commence vide
    public Station(String name, int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity must be >= 0");
        }
        this.name = name;
        this.capacity = capacity;
        this.bikes = new ArrayList<>();
    }
    public List<Bike> getBikes() {
        return List.copyOf(bikes);
    }
    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFull() {
        return bikes.size() >= capacity;
    }

  
    public void addBike(Bike bike) {
        if (isFull()) {
            throw new IllegalStateException("Station is full");
        }
        if (containsBike(bike)) {
            throw new IllegalArgumentException("Le vélo " + bike.getId() + " est déjà dans la station");
        }
        bikes.add(bike);
    }

    public void removeBike(Bike bike) {
        if (!containsBike(bike)) {
            throw new IllegalArgumentException("Le vélo " + bike.getId() + " n'est pas dans la station");
        }
        bikes.remove(bike);
    }

    public boolean containsBike(Bike bike) {
        return bikes.contains(bike);
    }

    public int getBikeCount() {
        return bikes.size();
    }
}
