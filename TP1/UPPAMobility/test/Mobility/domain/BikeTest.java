package Mobility.domain;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {
    @Test
    void testBikeCanBeRented() {
        Bike bike = new Bike("B-101");
        assertTrue(bike.canBeRented());
    }
}
