package Mobility.application;

import java.util.List;

import Mobility.domain.Station;

public interface StationRepository {
    void saveStations(List<Station> stations) throws PersistenceException;
    List<Station> loadStations() throws PersistenceException;
}
