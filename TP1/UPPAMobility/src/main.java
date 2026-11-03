import Mobility.*;
import java.time.LocalDateTime;
public class main {
    public static void main(String[] args) {
        User user1 = new User("1", "Alice");
        Bike bike1 = new Bike("bike1");
        Bike bike2 = new Bike("bike2");
        Station station1 = new Station("Station 1", 2);
        station1.addBike(bike1);
        station1.addBike(bike2);



        MobilityService mobilityService = new MobilityService();
        LocalDateTime startTime = LocalDateTime.now();
        Rental rental1 = mobilityService.rentbike(user1, bike1, station1, startTime);
        System.out.println("User " + user1.getName() + " rented bike " + bike1.getId() + " at " + startTime);
        System.out.println("Bike " + bike1.getId() + " is rented: " + rental1.isActive   ());
        Rental rental2 = mobilityService.rentbike(user1, bike1, station1, startTime);
        mobilityService.returnBike(rental1, station1, LocalDateTime.now());
        System.out.println("User " + user1.getName() + " returned bike " + bike1.getId() + " at " + rental1.getreturnTime());
        
    }
}
