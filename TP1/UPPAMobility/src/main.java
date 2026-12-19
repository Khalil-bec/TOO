import Mobility.*;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import Mobility.logging.FileEventLogger;


public class main {
    public static void main (String[] args) {
        Station station1 = new Station("Station 1", 10);
        User u1 = new User("k1", "khalil");
        //Path logPath = Path.of("TP1/UPPAMobility/mobility.log");
        MobilityService test = new MobilityService();

        test.addObserver(new ConsoleObserevr());

        //test sur velo classique 
        Bike bike1 = new Bike("Bike 1");
        station1.addBike(bike1);
        Rental testRental = test.rentbike(u1, bike1, station1, LocalDateTime.of(2026,11,13,9,0));
        System.out.println("is bike 1 available while being rented: " + bike1.isAvailable());
        test.returnBike(testRental, station1, LocalDateTime.of(2026,11,13,9,30));
        System.out.println("is bike 1 available after  being rented: " + bike1.isAvailable());
     

        //test pour velo elcrtique chargé
        Bike bike2 = new ElectricBike("Bike 2",50);
        station1.addBike(bike2);
        System.out.println("can bike2 be rented :" + bike2.canBeRented());
        Rental testRental2 = test.rentbike(u1, bike2, station1, LocalDateTime.of(2026,11,13,9,0)) ;
        System.out.println("is bike 2 available while being rented: " + bike2.isAvailable());
        Bike bike3 = new Bike("b54");
        System.out.println("can bike3 be rented with 10 battery :" + bike3.canBeRented());
        test.returnBike(testRental2, station1, LocalDateTime.of(2026,11,13,9,30));
        


        // test velo electrique avec battery insuffisante 
        Bike bike4 = new ElectricBike("Bike 3",5);
        station1.addBike(bike4);
        //Rental failedTest = test.rentbike(u1, bike4, station1, LocalDateTime.of(2026,11,13,9,30) );

        Pricing fixed = new fixedPrice();
        Pricing perMinute = new PerMinutePrice();

        System.out.println("bike 1, fixed      : " + fixed.Price(testRental.getDuration()));
        System.out.println("bike 1, per minute : " + perMinute.Price(testRental.getDuration()));
        System.out.println("bike 2, fixed      : " + fixed.Price(testRental2.getDuration()));
        System.out.println("bike 2, per minute : " + perMinute.Price(testRental2.getDuration()));
    
    }
}
