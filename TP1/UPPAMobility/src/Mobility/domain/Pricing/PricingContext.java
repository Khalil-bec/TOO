package Mobility.domain.Pricing;
import java.math.BigDecimal;
import java.time.Duration;

public class PricingContext {
    private Pricing pricingStrategy;

    public PricingContext(Pricing pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }
    public void setPricingStrategy(Pricing pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public BigDecimal getPrice(Duration duration) {
        return pricingStrategy.Price(duration);
    }
}
