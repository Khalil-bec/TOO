package Mobility.application;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;
import Mobility.domain.Rental;
import Mobility.domain.Station;
import Mobility.domain.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ObserverTest {

    @Test
    void notifiedOnlyAfterSuccess() {
        List<Rental> notified = new ArrayList<>();
        MobilityService service = new MobilityService();
        service.addObserver(new RentalObserver() {
            public void onstart(Rental rental) { notified.add(rental); }
            public void onEnd(Rental rental) { }
        });
        Station station = new Station("Campus Nord", 5);
        Bike bike = new Bike("B-104");
        Bike lowBattery = new ElectricBike("EB-205", 5);
        station.addBike(bike);
        station.addBike(lowBattery);
        User alice = new User("U-1", "Alice");
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);

        service.rentbike(alice, bike, station, start);
        assertThrows(IllegalStateException.class, () -> service.rentbike(alice, lowBattery, station, start));

        assertEquals(1, notified.size());
    }

    @Test
    void brokenObserverDoesNotBreakRental() {
        List<Rental> notified = new ArrayList<>();
        MobilityService service = new MobilityService();
        service.addObserver(new RentalObserver() {
            public void onstart(Rental rental) { throw new RuntimeException("observer down"); }
            public void onEnd(Rental rental) { }
        });
        service.addObserver(new RentalObserver() {
            public void onstart(Rental rental) { notified.add(rental); }
            public void onEnd(Rental rental) { }
        });
        Station station = new Station("Campus Nord", 5);
        Bike bike = new Bike("B-104");
        station.addBike(bike);

        Rental rental = service.rentbike(new User("U-1", "Alice"), bike, station, LocalDateTime.of(2026, 11, 13, 9, 0));

        assertTrue(rental.isActive());
        assertEquals(1, notified.size());
    }
}