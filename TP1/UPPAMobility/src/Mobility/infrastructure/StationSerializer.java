package Mobility.infrastructure;
import java.util.ArrayList;
import java.util.List;
import Mobility.application.PersistenceException;
import Mobility.domain.Bike;
import Mobility.domain.ElectricBike;
import Mobility.domain.Station;


public class StationSerializer {
    public String serialize(List<Station> stations) {
        StringBuilder sb = new StringBuilder();
        for (Station station : stations) {
            sb.append("STATION").append(",").append(station.getName()).append(",").append(station.getCapacity()).append("\n");
            for  (Bike bike : station.getBikes()) {
                if (bike instanceof ElectricBike e) {
                    sb.append("EBIKE").append(",").append(e.getId()).append(",").append(e.getBatteryLevel()).append("\n");
                } else {
                    sb.append("BIKE").append(",").append(bike.getId()).append("\n");
                }
            }
        }
        return sb.toString();
    }
    public List<Station> deserialize(String data) throws PersistenceException {
        String[] lines = data.split("\n");
        List<Station> stations = new ArrayList<>();
        Station currentStation = null;
        for (String line : lines) {
            String[] parts = line.split(",");
            
            try{
            switch (parts[0]) {
                case "STATION" -> {
                    if (parts.length != 3) {
                        throw new PersistenceException("Invalid station line: " + line);
                    }
                    String name = parts[1];
                    int capacity;
                    try {
                        capacity = Integer.parseInt(parts[2]);
                    } catch (NumberFormatException e) {
                        throw new PersistenceException("Invalid capacity for station: " + line);
                    }
                    currentStation = new Station(name, capacity);
                    stations.add(currentStation);
                }
                case "BIKE" -> {
                    if (currentStation == null) {
                        throw new PersistenceException("Bike without a station: " + line);
                    }
                    if (parts.length != 2) {
                        throw new PersistenceException("Invalid bike line: " + line);
                    }
                    String id = parts[1];
                    Bike bike = new Bike(id);
                    currentStation.addBike(bike);
                }
                case "EBIKE" -> {
                    if (currentStation == null) {
                        throw new PersistenceException("Electric bike without a station: " + line);
                    }
                    if (parts.length != 3) {
                        throw new PersistenceException("Invalid electric bike line: " + line);
                    }
                    String id = parts[1];
                    int batteryLevel;
                    try {
                        batteryLevel = Integer.parseInt(parts[2]);
                    } catch (NumberFormatException e) {
                        throw new PersistenceException("Invalid battery level for electric bike: " + line);
                    }
                    ElectricBike ebike = new ElectricBike(id, batteryLevel);
                    currentStation.addBike(ebike);
                }
                default -> throw new PersistenceException("Unknown line type: " + line);
            }
        }catch (IllegalArgumentException | IllegalStateException e) {
            throw new PersistenceException("Error while deserializing: " + e.getMessage());
        }
        }
        return stations;
    }
}
