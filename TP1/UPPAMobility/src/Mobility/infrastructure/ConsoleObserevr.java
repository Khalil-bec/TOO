package Mobility.infrastructure;

import Mobility.application.RentalObserver;
import Mobility.domain.Rental;

public class ConsoleObserevr implements RentalObserver {
    @Override
    public void onstart(Rental rental) {
        System.out.println("[notification] Rental started: " + rental.getBike().getId() + " by user: " + rental.getUser().getName());
    }

    @Override
    public void onEnd(Rental rental) {
        System.out.println("[notification] Rental ended: " + rental.getBike().getId() + " by user: " + rental.getUser().getName());
    }

}
