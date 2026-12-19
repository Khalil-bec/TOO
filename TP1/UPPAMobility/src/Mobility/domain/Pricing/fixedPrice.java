package Mobility.domain.Pricing;
import java.time.Duration;
import java.math.BigDecimal;

public class fixedPrice implements Pricing {
    @Override
    public BigDecimal Price(Duration duration) {
        return new BigDecimal("2.0");
    }

}
