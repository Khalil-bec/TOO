package Mobility.infrastructure;

import java.util.List;

import Mobility.application.PersistenceException;
import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;
import Mobility.domain.Station;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StationSerializerTest {

    @Test
    void serializeThenDeserializeGivesSameData() throws PersistenceException {
        Station nord = new Station("Campus Nord", 5);
        nord.addBike(new Bike("B-104"));
        nord.addBike(new ElectricBike("EB-201", 80));
        Station biblio = new Station("Bibliotheque", 3);
        biblio.addBike(new Bike("B-105"));
        StationSerializer serializer = new StationSerializer();

        List<Station> loaded = serializer.deserialize(serializer.serialize(List.of(nord, biblio)));

        assertEquals(2, loaded.size());
        assertEquals("Campus Nord", loaded.get(0).getName());
        assertEquals(5, loaded.get(0).getCapacity());
        assertEquals("B-104", loaded.get(0).getBikes().get(0).getId());
        assertInstanceOf(ElectricBike.class, loaded.get(0).getBikes().get(1));
        assertEquals(80, ((ElectricBike) loaded.get(0).getBikes().get(1)).getBatteryLevel());
        assertEquals("Bibliotheque", loaded.get(1).getName());
        assertEquals(1, loaded.get(1).getBikeCount());
    }

    @Test
    void invalidDataIsRejected() {
        StationSerializer serializer = new StationSerializer();

        assertThrows(PersistenceException.class, () -> serializer.deserialize("STATION,A,2\nBIKE,B1\nBIKE,B2\nBIKE,B3"));
        assertThrows(PersistenceException.class, () -> serializer.deserialize("STATION,A,2\nEBIKE,E1,150"));
        assertThrows(PersistenceException.class, () -> serializer.deserialize("STATION,A,2\nKHALIL,S1"));
    }
}