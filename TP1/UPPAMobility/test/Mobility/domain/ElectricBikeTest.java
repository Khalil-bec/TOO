package Mobility.domain;

import org.junit.jupiter.api.Test;

import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;

import static org.junit.jupiter.api.Assertions.*;


class ElectricBikeTest {
    @Test
    void batteryAtThresholdAllowsRental() {
        Bike bike = new ElectricBike("EB-201", 10);
        assertTrue(bike.canBeRented());
    }
    @Test
    void batteryLessThan10NoRental() {
        Bike bike = new ElectricBike("EB-202", 5);
        assertFalse(bike.canBeRented());
    }
    @Test 
    void batteryGreaterThan10AllowsRental() {
        Bike bike = new ElectricBike("EB-203", 50);
        assertTrue(bike.canBeRented());
    }
    @Test 
    void batteryNegativeException() {
        assertThrows(IllegalArgumentException.class,
            () -> new ElectricBike("EB-NEG", -1));
    }
    @Test 
    void batteryPlus100Exception() {
        assertThrows(IllegalArgumentException.class,
            () -> new ElectricBike("EB-101  ", 101));
    }
}
