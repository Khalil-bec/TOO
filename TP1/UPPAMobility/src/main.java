import Mobility.*;
import java.time.LocalDateTime;
public class main {
    public static void main (String[] args) {
        Station station1 = new Station("Station 1", 1);
        Bike bike1 = new Bike("Bike 1");
        station1.addBike(bike1);
        Bike bike2 = new Bike("Bike 2");
        station1.addBike(bike2); // 
        
    }
}
