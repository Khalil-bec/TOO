package Mobility.infrastructure;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

import Mobility.application.PersistenceException;
import Mobility.application.StationRepository;
import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;
import Mobility.domain.Station;

public class DBStationRepository implements StationRepository {
    private final String url="jdbc:postgresql://localhost:5432/mobility";
    private final String user="mobility";
    private final String password="mobility";

   
    @Override
    public void saveStations(List<Station> stations) throws PersistenceException {
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            connection.setAutoCommit(false);
            try (Statement delete = connection.createStatement();
                 PreparedStatement insertStation = connection.prepareStatement("INSERT INTO station (name, capacity) VALUES (?, ?)");
                 PreparedStatement insertBike = connection.prepareStatement("INSERT INTO bike (id, station_name, battery_level) VALUES (?, ?, ?)")) {
                delete.executeUpdate("DELETE FROM bike");
                delete.executeUpdate("DELETE FROM station");
                for (Station station : stations) {
                    insertStation.setString(1, station.getName());
                    insertStation.setInt(2, station.getCapacity());
                    insertStation.executeUpdate();
                    for (Bike bike : station.getBikes()) {
                        insertBike.setString(1, bike.getId());
                        insertBike.setString(2, station.getName());
                        if (bike instanceof ElectricBike e) {
                            insertBike.setInt(3, e.getBatteryLevel());
                        } else {
                            insertBike.setNull(3, Types.INTEGER);
                        }
                        insertBike.executeUpdate();
                    }
                }
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new PersistenceException("Database error while saving: " + e.getMessage());
        }
    }

    @Override
    public List<Station> loadStations() throws PersistenceException {
        List<Station> stations = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement selectStations = connection.createStatement();
             PreparedStatement selectBikes = connection.prepareStatement("SELECT id, battery_level FROM bike WHERE station_name = ? ORDER BY id");
             ResultSet stationRows = selectStations.executeQuery("SELECT name, capacity FROM station ORDER BY name")) {
            while (stationRows.next()) {
                Station station = new Station(stationRows.getString("name"), stationRows.getInt("capacity"));
                selectBikes.setString(1, station.getName());
                try (ResultSet bikeRows = selectBikes.executeQuery()) {
                    while (bikeRows.next()) {
                        String id = bikeRows.getString("id");
                        int battery = bikeRows.getInt("battery_level");
                        station.addBike(bikeRows.wasNull() ? new Bike(id) : new ElectricBike(id, battery));
                    }
                }
                stations.add(station);
            }
        } catch (SQLException e) {
            throw new PersistenceException("Database error while loading: " + e.getMessage());
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new PersistenceException("Invalid data in database: " + e.getMessage());
        }
        return stations;
    }
}
