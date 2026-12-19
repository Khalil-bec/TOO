package Mobility.domain.Pricing;

import java.time.Duration;
import java.math.BigDecimal;

public class PerMinutePrice implements Pricing {
    private static final BigDecimal perMinute= new BigDecimal("0.05");

    @Override
    public BigDecimal Price(Duration duration) {
        return (perMinute.multiply(BigDecimal.valueOf(duration.toMinutes()) ));
   
    }

}
