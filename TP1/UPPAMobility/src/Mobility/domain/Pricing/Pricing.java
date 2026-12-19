package Mobility.domain.Pricing;

import java.time.Duration;
import java.math.BigDecimal;
public interface Pricing {
    BigDecimal Price(Duration duration);
}
