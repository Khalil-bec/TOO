import Mobility.*;
import java.time.LocalDateTime;
public class main {
    public static void main (String[] args) {
        Station station1 = new Station("Station 1", 1);
        Bike bike1 = new Bike("Bike 1");
        station1.addBike(bike1);
        User khalil1 = new User("K1", "Khalil");  
        User khalil2 = new User("K2", "Khalil");
        MobilityService mobilityService = new MobilityService();
        Rental rental1 = mobilityService.rentbike(khalil1, bike1, station1, LocalDateTime.now());
        Rental rental2 = mobilityService.rentbike(khalil2, bike1, station1, LocalDateTime.now());      
    }
}
