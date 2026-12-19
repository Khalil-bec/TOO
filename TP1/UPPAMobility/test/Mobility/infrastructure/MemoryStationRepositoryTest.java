package Mobility.infrastructure;

import java.util.List;

import Mobility.application.PersistenceException;
import Mobility.application.StationRepository;
import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;
import Mobility.domain.Station;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MemoryStationRepositoryTest {

    @Test
    void saveThenLoad() throws PersistenceException {
        Station nord = new Station("Campus Nord", 5);
        nord.addBike(new Bike("B-104"));
        nord.addBike(new ElectricBike("EB-201", 80));
        StationRepository repository = new MemoryStationRepository();

        repository.saveStations(List.of(nord));
        List<Station> loaded = repository.loadStations();

        assertEquals("Campus Nord", loaded.get(0).getName());
        assertEquals(5, loaded.get(0).getCapacity());
        assertEquals(2, loaded.get(0).getBikeCount());
        ElectricBike ebike = assertInstanceOf(ElectricBike.class, loaded.get(0).getBikes().get(1));
        assertEquals(80, ebike.getBatteryLevel());
    }

    @Test
    void changingOriginalAfterSaveDoesNotChangeSave() throws PersistenceException {
        Station nord = new Station("Campus Nord", 5);
        Bike b1 = new Bike("B-104");
        nord.addBike(b1);
        nord.addBike(new Bike("B-105"));
        StationRepository repository = new MemoryStationRepository();

        repository.saveStations(List.of(nord));
        nord.removeBike(b1);

        assertEquals(2, repository.loadStations().get(0).getBikeCount());
    }

    @Test
    void loadBeforeSaveIsRejected() {
        StationRepository repository = new MemoryStationRepository();

        assertThrows(PersistenceException.class, () -> repository.loadStations());
    }
}