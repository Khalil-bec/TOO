package Mobility.application;

import Mobility.domain.Rental;

public interface RentalObserver {
    void onstart(Rental rental);
    void  onEnd(Rental rental);
}
