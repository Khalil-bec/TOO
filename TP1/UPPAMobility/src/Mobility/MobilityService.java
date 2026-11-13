package Mobility;
import java.time.LocalDateTime;


public class MobilityService {


    public Rental rentbike(User user , Bike bike,Station station , LocalDateTime starttime){
        if ( !bike.isAvailable()){throw new IllegalStateException ( " Bike is not available " ) ;}
        if ( !station.containsBike(bike)){throw new IllegalArgumentException ("Bike does not belong to this statio");}
        station.removeBike(bike);
        bike.setAvailable(false);
        return new Rental(user,bike,starttime);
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
}
