package Mobility.infrastructure;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import Mobility.application.EventLogger;

import java.io.IOException;

public class FileEventLogger  implements EventLogger {
    
    private Path path;

    public FileEventLogger(Path path) {
        this.path = path;
    }
    private void writeFile(String message) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        Files.writeString(  path,
                             "[" + timestamp + "] " + message + System.lineSeparator(),
                             StandardOpenOption.CREATE,
                             StandardOpenOption.APPEND);

    }
    @Override
    public void logInfo(String message) throws IOException {
        writeFile("INFO - " + message);
    }

    @Override
    public void logError(String message) throws IOException {              
        writeFile("ERROR - " + message);
    }

}
