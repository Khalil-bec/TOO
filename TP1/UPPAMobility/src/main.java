import Mobility.*;

import java.nio.file.Path;
//import java.time.LocalDateTime;
import java.util.List;
//import Mobility.logging.FileEventLogger;
import Mobility.persistence.FileStationRepository;
import Mobility.persistence.PersistenceException;
import Mobility.persistence.StationRepository;


public class main {
    public static void main (String[] args) {
                Station nord = new Station("Campus Nord", 5);
        Station biblio = new Station("Bibliotheque", 3);
        nord.addBike(new Bike("B-104"));
        nord.addBike(new ElectricBike("EB-201", 80));
        biblio.addBike(new Bike("B-105"));

        StationRepository repository = new FileStationRepository(Path.of("TP1/UPPAMobility/stations.txt"));
        try {
            repository.saveStations(List.of(nord, biblio));
            List<Station> loaded = repository.loadStations();
            for (Station station : loaded) {
                System.out.println(station.getName() + " (capacity " + station.getCapacity() + ")");
                for (Bike bike : station.getBikes()) {
                    if (bike instanceof ElectricBike e) {
                        System.out.println("  " + e.getId() + " electric, battery " + e.getBatteryLevel());
                    } else {
                        System.out.println("  " + bike.getId());
                    }
                }
            }
        } catch (PersistenceException e) {
            System.out.println("Persistence error: " + e.getMessage());
        }
    
    }
}
