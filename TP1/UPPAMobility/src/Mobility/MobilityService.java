package Mobility;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MobilityService {
        private  List<Rental> rentals = new ArrayList<>();


    public Rental rentbike(User user , Bike bike,Station station , LocalDateTime starttime){
        if ( !bike.canBeRented()){throw new IllegalStateException ( " Bike cannot be rented " ) ;}
        if ( !station.containsBike(bike)){throw new IllegalArgumentException ("Bike does not belong to this statio");}
        station.removeBike(bike);
        bike.setAvailable(false);
        Rental rental = new Rental(user,bike,starttime);
        rentals.add(rental);
        return rental;
    
    }

    public void returnBike(Rental rental, Station station, LocalDateTime returntime) {
        if (!rental.isActive()) {
            throw new IllegalStateException("Rental is not active");
        }
        if (station.isFull()){throw new IllegalStateException("Station is full");}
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
