package Mobility.infrastructure;
import Mobility.application.PersistenceException;
import Mobility.application.StationRepository;
import Mobility.domain.Station;
import java.util.List;

public class MemoryStationRepository implements StationRepository {
    private final StationSerializer serializer = new StationSerializer();
    private String serializedData;

   

    @Override
    public void saveStations(List<Station> stations) throws PersistenceException {
        serializedData = serializer.serialize(stations);
    }

    @Override
    public List<Station> loadStations()throws PersistenceException {
        if (serializedData == null) {
            throw new PersistenceException("Nothing has been saved yet");
        }
        return serializer.deserialize(serializedData);
    }

}
