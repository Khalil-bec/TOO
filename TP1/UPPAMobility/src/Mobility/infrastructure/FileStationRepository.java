package Mobility.infrastructure;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import Mobility.application.PersistenceException;
import Mobility.application.StationRepository;
import Mobility.domain.Station;

import java.util.List;
import java.nio.charset.StandardCharsets;
public class FileStationRepository implements StationRepository {
    private final Path filePath;
    private final StationSerializer serializer;

    public FileStationRepository(Path filePath) {
        this.filePath = filePath;
        this.serializer = new StationSerializer();
    }

    @Override
    public void saveStations(List<Station> stations) throws PersistenceException {
        String serializedData = serializer.serialize(stations);
        try {
            Files.writeString(filePath, serializedData, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new PersistenceException("Error writing to file: " + e.getMessage());
        }
    }

    @Override
    public List<Station> loadStations() throws PersistenceException {
        if (!Files.exists(filePath)) {
            throw new PersistenceException("File not found: " + filePath);
        }
        try {
            String data = Files.readString(filePath, StandardCharsets.UTF_8);
            return serializer.deserialize(data);
        } catch (IOException e) {
            throw new PersistenceException("Error reading from file: " + e.getMessage());
        }
    }

}
