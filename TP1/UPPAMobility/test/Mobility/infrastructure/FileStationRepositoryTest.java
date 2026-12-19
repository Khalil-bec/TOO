package Mobility.infrastructure;

import java.nio.file.Path;
import java.util.List;

import Mobility.application.PersistenceException;
import Mobility.application.StationRepository;
import Mobility.domain.ElectricBike;
import Mobility.domain.Station;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

public class FileStationRepositoryTest {

    @TempDir
    Path dir;

    @Test
    void saveThenLoad() throws PersistenceException {
        Station nord = new Station("Campus Nord", 5);
        nord.addBike(new ElectricBike("EB-201", 80));
        StationRepository repository = new FileStationRepository(dir.resolve("stations.txt"));

        repository.saveStations(List.of(nord));
        List<Station> loaded = repository.loadStations();

        assertEquals("Campus Nord", loaded.get(0).getName());
        assertEquals(5, loaded.get(0).getCapacity());
        ElectricBike ebike = assertInstanceOf(ElectricBike.class, loaded.get(0).getBikes().get(0));
        assertEquals(80, ebike.getBatteryLevel());
    }

    @Test
    void missingFileIsRejected() {
        StationRepository repository = new FileStationRepository(dir.resolve("missing.txt"));

        assertThrows(PersistenceException.class, () -> repository.loadStations());
    }
}