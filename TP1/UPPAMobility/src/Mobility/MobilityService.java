package Mobility;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hamcrest.core.Is;

import Mobility.errors.*;

public class MobilityService {
        private  List<Rental> rentals = new ArrayList<>();

    private boolean isBikeInUse(Bike bike) {
        for (Rental rental : rentals) {
            if (rental.isActive() && rental.getBike().getId().equals(bike.getId())) {
                return true;
            }
        }
        return false;
    }

    private void validateREntal(User user, Bike bike, Station station, LocalDateTime starttime) {
       if (starttime == null || user == null || bike == null || station == null) {
            throw new IllegalArgumentException("Start time, user, bike, and station must not be null");
        }
        if (isBikeInUse(bike)) {
            throw new RentalRejectedException("Bike is already rented");
        }
        if ( !bike.canBeRented()){throw new RentalRejectedException ( " Bike cannot be rented " ) ;}

        if ( !station.containsBike(bike)){throw new IllegalArgumentException ("Bike does not belong to this statio");}

    }

    public Rental rentbike(User user , Bike bike,Station station , LocalDateTime starttime){
        validateREntal(user, bike, station, starttime);
        try{
            station.removeBike(bike);
            bike.setAvailable(false);
            Rental rental = new Rental(user,bike,starttime);
            rentals.add(rental);
            return rental;
        }catch (Exception e){
            throw new RentalProcessingException("Error processing rental", e);
        }
        
    
    }

    public void returnBike(Rental rental, Station station, LocalDateTime returntime) {
        if (!rental.isActive()) {
            throw new IllegalStateException("Rental is not active");
        }
        if (station.isFull()){throw new StationFullException("station is full");}
        rental.finish(returntime);
        rental.getBike().setAvailable(true);
        station.addBike(rental.getBike());
    }
    public int getActiveRentalCount() {
        int count = 0;
        for (Rental rental : rentals) {
            if (rental.isActive()) {
                count++;
            }
        }
        return count;
    }


}
