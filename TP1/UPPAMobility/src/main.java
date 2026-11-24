import Mobility.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;


public class main {
    public static void main (String[] args) {
        Station station1 = new Station("Station 1", 1);
        Bike bike1 = new Bike("Bike 1");
        Bike bike2 = new ElectricBike("Bike 2",50);
        Bike bike3 = new ElectricBike("Bike 3",5);
        List<Bike> bikes = new ArrayList<>();
        bikes.add(bike1);
        bikes.add(bike2);
        bikes.add(bike3);
        
        for (Bike velo : bikes) {
            System.out.println("velo : id = "+ velo.getId() + " , est ce qu'elle est empruntable : " + velo.canBeRented());
        }
     
    }
}
