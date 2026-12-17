package Mobility;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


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
    private void validateReturn(Rental rental, Station station, LocalDateTime returntime) {
        if (rental == null || station == null || returntime == null) {
            throw new IllegalArgumentException("Rental, station, and return time must not be null");
        }
        if (!rental.isActive() || !rentals.contains(rental)) {
            throw new RentalRejectedException("Rental is not active");
        }
        if (station.isFull()) {
            throw new StationFullException("Station is full");
        }
        if (returntime.isBefore(rental.getStartTime())) {
            throw new IllegalArgumentException("Return time cannot be before rental start time");
        }
    }
    
    public void returnBike(Rental rental, Station station, LocalDateTime returntime) {
        validateReturn(rental, station, returntime);
        try{
            station.addBike(rental.getBike());
            rental.finish(returntime);
            rental.getBike().setAvailable(true);
        }catch (Exception e){
            throw new RentalProcessingException("Error processing return", e);
        }
        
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
