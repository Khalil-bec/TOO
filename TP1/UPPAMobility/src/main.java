import Mobility.*;
import java.time.LocalDateTime;
public class main {
    public static void main (String[] args) {
        Station station1 = new Station("Station 1", 1);
        Bike bike1 = new Bike("Bike 1");
        Bike bike2 = new Bike("Bike 2");
        station1.addBike(bike1);
        User khalil1 = new User("K1", "Khalil");  
        MobilityService mobilityService = new MobilityService();
        Rental rental1 = mobilityService.rentbike(khalil1, bike1, station1, LocalDateTime.of(2026,11,13,10,0));
        station1.addBike(bike2);
        mobilityService.returnBike(rental1, station1, LocalDateTime.of(2026,11,13,12,0));
             
    }
}
