package Mobility.application;


import java.time.LocalDateTime;

import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;
import Mobility.domain.Rental;
import Mobility.domain.Station;
import Mobility.domain.User;
import Mobility.errors.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MobilityServiceTest {
    

    @Test 
    void RentBikeTest() {
        Bike bike1 = new Bike("B-104");
        Bike bike2 = new Bike("B-105");
        Station CampusNord = new Station("Campus Nord", 5);
        User Alice = new User("U-1", "Alice");
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);
        MobilityService service = new MobilityService();
        CampusNord.addBike(bike1);
        CampusNord.addBike(bike2);
        Rental rental1 = service.rentbike(Alice, bike1, CampusNord, start);

        assertTrue(rental1.isActive());
        assertEquals(Alice, rental1.getUser());
        assertEquals(bike1, rental1.getBike());
        assertFalse(CampusNord.containsBike(bike1));
        assertFalse(bike1.isAvailable());
        assertTrue(CampusNord.containsBike(bike2));
        assertTrue(bike2.isAvailable());
    }

    @Test 
    void rentElectricBikeTest(){
        Bike Ebike = new ElectricBike("EB-201", 50);   
        Station CampusNord = new Station("Campus Nord", 5);
        User Alice = new User("U-1", "Alice");
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);
        MobilityService service = new MobilityService();
        CampusNord.addBike(Ebike);
        Rental rental = service.rentbike(Alice, Ebike, CampusNord, start);

        assertTrue(rental.isActive());
        assertEquals(Ebike, rental.getBike());
        assertFalse(CampusNord.containsBike(Ebike));
        assertFalse(Ebike.isAvailable());

    }

    @Test 
    void returnBikeTest() {
        Bike bike1 = new Bike("B-104");
        Station CampusNord = new Station("Campus Nord", 5);
        Station Bibliothèque = new Station("Bib", 5);
        User Alice = new User("U-1", "Alice");
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);
        LocalDateTime end = LocalDateTime.of(2026, 11, 13, 9, 30);
        MobilityService service = new MobilityService();
        CampusNord.addBike(bike1);
        Rental rental1 = service.rentbike(Alice, bike1, CampusNord, start);
        service.returnBike(rental1, Bibliothèque, end);

        assertFalse(rental1.isActive());
        assertEquals(end, rental1.getreturnTime());
        assertTrue(Bibliothèque.containsBike(bike1));
        assertTrue(bike1.isAvailable());
    }
        
    @Test
    void rentElectricBikelowBattery() {
        Bike ebike = new ElectricBike("EB-205", 5);
        Station campusNord = new Station("Campus Nord", 5);
        User alice = new User("U-1", "Alice");
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);
        MobilityService service = new MobilityService();
        campusNord.addBike(ebike);

        int bikesBefore = campusNord.getBikeCount();
        boolean availableBefore = ebike.isAvailable();
        int activeBefore = service.getActiveRentalCount();

        assertThrows(RentalRejectedException.class,
            () -> service.rentbike(alice, ebike, campusNord, start));

        assertTrue(campusNord.containsBike(ebike));
        assertEquals(bikesBefore, campusNord.getBikeCount());
        assertEquals(availableBefore, ebike.isAvailable());
        assertEquals(activeBefore, service.getActiveRentalCount());
    }

    @Test
    void rentSameBikeTwice() {
        Bike ebike = new ElectricBike("EB-201", 50);
        Station campusNord = new Station("Campus Nord", 5);
        User alice = new User("U-1", "Alice");
        User bob = new User("U-2", "Bob");
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);
        MobilityService service = new MobilityService();
        campusNord.addBike(ebike);

        Rental first = service.rentbike(alice, ebike, campusNord, start);

        assertThrows(RentalRejectedException.class,
            () -> service.rentbike(bob, ebike, campusNord, start.plusMinutes(5)));

        assertTrue(first.isActive());
        assertEquals(alice, first.getUser());
        assertEquals(1, service.getActiveRentalCount());
        assertFalse(ebike.isAvailable());
    }

    
    @Test
    void returnBike_toFullStation() {
        Bike bike = new Bike("B-104");
        Station campusNord = new Station("Campus Nord", 5);
        Station full = new Station("Bibliothèque", 1);
        full.addBike(new Bike("B-300"));          // bikes == capacity
        User alice = new User("U-1", "Alice");
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);
        MobilityService service = new MobilityService();
        campusNord.addBike(bike);
        Rental rental = service.rentbike(alice, bike, campusNord, start);

        int bikesBefore = full.getBikeCount();

        assertThrows(StationFullException.class,
            () -> service.returnBike(rental, full, start.plusMinutes(30)));

        assertEquals(bikesBefore, full.getBikeCount());
        assertFalse(full.containsBike(bike));
        assertTrue(rental.isActive());
        assertFalse(bike.isAvailable());
    }
}
