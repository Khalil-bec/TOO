import Mobility.application.MobilityService;
import Mobility.application.PersistenceException;
import Mobility.application.StationRepository;
import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;
import Mobility.domain.Rental;
import Mobility.domain.Station;
import Mobility.domain.User;
import Mobility.domain.Pricing.PerMinutePrice;
import Mobility.domain.Pricing.PricingContext;
import Mobility.domain.Pricing.fixedPrice;
import Mobility.infrastructure.ConsoleObserevr;
import Mobility.infrastructure.FileEventLogger;
import Mobility.infrastructure.FileStationRepository;
import java.nio.file.Path;
import java.time.LocalDateTime;
//import java.time.LocalDateTime;
import java.util.List;


public class main {
    public static void main(String[] args) {
        // la création de stations et de vélos 
        Station nord = new Station("Campus Nord", 5);
        Station biblio = new Station("Bibliotheque", 3);
        Bike bike = new Bike("B-104");
        Bike ebike = new ElectricBike("EB-201", 80);
        nord.addBike(bike);
        nord.addBike(ebike);

        MobilityService service = new MobilityService(new FileEventLogger(Path.of("TP1/UPPAMobility/mobility.log")));
        service.addObserver(new ConsoleObserevr());
        User alice = new User("U-1", "Alice");

        // un emprunt et une restitution
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 9, 0);
        Rental rental = service.rentbike(alice, bike, nord, start);
        service.returnBike(rental, biblio, start.plusMinutes(10).plusSeconds(45));
        System.out.println("\n");

        // le calcul du coût d’une location terminée
        PricingContext pricing = new PricingContext(new fixedPrice());
        System.out.println("Fixed price      : " + pricing.getPrice(rental.getDuration()) + " EUR");
        pricing.setPricingStrategy(new PerMinutePrice());
        System.out.println("Per-minute price : " + pricing.getPrice(rental.getDuration()) + " EUR");
        System.out.println("\n");

        //   la sauvegarde et la restauration des stations et vélos.
        System.out.println("Active rentals   : " + service.getActiveRentalCount());
        StationRepository repository = new FileStationRepository(Path.of("TP1/UPPAMobility/stations.txt"));   
        try {
            repository.saveStations(List.of(nord, biblio));
            List<Station> loaded = repository.loadStations();
            for (Station station : loaded) {
                System.out.println(station.getName() + " (capacity " + station.getCapacity() + ")");
                for (Bike b : station.getBikes()) {
                    if (b instanceof ElectricBike e) {
                        System.out.println("  " + e.getId() + " electric, battery " + e.getBatteryLevel() + "%");
                    } else {
                        System.out.println("  " + b.getId());
                    }
                }
            }
        } catch (PersistenceException e) {
            System.out.println("Persistence error: " + e.getMessage());
        }
    }
}
