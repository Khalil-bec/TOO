package Mobility.domain.Pricing;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import Mobility.domain.Bike;
import Mobility.domain.Rental;
import Mobility.domain.User;


import static org.junit.jupiter.api.Assertions.*;

public class PricingTest {

    @Test
    void perMinuteCountsOnlyFullMinutes() {
        Pricing perMinute = new PerMinutePrice();

        assertEquals(new BigDecimal("0.50"), perMinute.Price(Duration.ofMinutes(10)));
        assertEquals(new BigDecimal("0.50"), perMinute.Price(Duration.ofSeconds(645)));
        assertEquals(new BigDecimal("0.00"), perMinute.Price(Duration.ofSeconds(59)));
    }

    @Test
    void sameRentalWithBothPolicies() {
        LocalDateTime start = LocalDateTime.of(2026, 11, 13, 9, 0);
        Rental rental = new Rental(new User("U-1", "Alice"), new Bike("B-104"), start);
        rental.finish(start.plusMinutes(10));

        assertEquals(new BigDecimal("2.0"), new fixedPrice().Price(rental.getDuration()));
        assertEquals(new BigDecimal("0.50"), new PerMinutePrice().Price(rental.getDuration()));
        assertEquals(start.plusMinutes(10), rental.getreturnTime());
    }

    @Test
    void activeRentalCannotBePriced() {
        Rental rental = new Rental(new User("U-1", "Alice"), new Bike("B-104"), LocalDateTime.of(2026, 11, 13, 9, 0));

        assertThrows(IllegalStateException.class, () -> new PerMinutePrice().Price(rental.getDuration()));
    }

    @Test
    void contextCanChangePolicy() {
        PricingContext context = new PricingContext(new fixedPrice());
        assertEquals(new BigDecimal("2.0"), context.getPrice(Duration.ofMinutes(10)));

        context.setPricingStrategy(new PerMinutePrice());
        assertEquals(new BigDecimal("0.50"), context.getPrice(Duration.ofMinutes(10)));
    }
}