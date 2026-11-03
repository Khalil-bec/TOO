package Mobility;
import java.time.LocalDateTime;


public class MobilityService {


    public Rental rentbike(User user , Bike bike,Station station , LocalDateTime starttime){
        if ( !bike.isAvailable()){throw new IllegalStateException ( " Bike is not available " ) ;}
        if ( !station.containsBike(bike)){throw new IllegalArgumentException ("Bike does not belong to this statio");}
        station.removeBike(bike);
        return new Rental(user,bike,starttime);
    }
}
