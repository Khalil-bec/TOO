package Mobility.persistence;

import java.util.List;
import Mobility.Station;

public interface StationRepository {
    void saveStations(List<Station> stations) throws PersistenceException;
    List<Station> loadStations() throws PersistenceException;
}
