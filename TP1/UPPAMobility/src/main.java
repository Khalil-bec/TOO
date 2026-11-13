import Mobility.*;
import java.time.LocalDateTime;
public class main {
    public static void main (String[] args) {
        Station Campus_Nord = new Station("Campus Nord", 10);
        Station Bibliotheque = new Station("Bibliotheque", 5);
        User Alice = new User("1", "Alice");
        Bike B104 = new Bike("B-104");
        MobilityService mobilityService = new MobilityService();


        Campus_Nord.addBike(B104);
        System.out.println("le velo est-il dans la station Campus Nord? " + Campus_Nord.containsBike(B104));
        
        
        Rental rental1 = mobilityService.rentbike(Alice, B104, Campus_Nord, LocalDateTime.of(2026,11,13,9,0));
        System.out.println("velo empruntée");
        System.out.println("la location est-elle active ? " + rental1.isActive());
        System.out.println("le velo est-il dans la station Campus Nord? " + Campus_Nord.containsBike(B104));
        
        
        mobilityService.returnBike(rental1, Bibliotheque, LocalDateTime.of(2026,11,13,11,0));
        System.out.println("velo retournée");
        System.out.println("la location est-elle active ? " + rental1.isActive());
        System.out.println("le velo est-il dans la station Bibliotheque ? " + Bibliotheque.containsBike(B104));

        
    }
}
