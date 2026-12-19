package Mobility.infrastructure;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.io.TempDir;

import Mobility.application.EventLogger;


public class FileEventLoggerTest {
    @Test
    void writesInfo(@TempDir Path dir) throws IOException {

        Path file = dir.resolve("test.log");
        
        EventLogger logger = new FileEventLogger(file);
        logger.logInfo("Rental accepted");
        String content = Files.readString(file);

        assertTrue(content.contains("INFO"));
        assertTrue(content.contains( "Rental accepted"));
    }
    @Test
    void writesERR(@TempDir Path dir) throws IOException {

        Path file = dir.resolve("test.log");
        
        EventLogger logger = new FileEventLogger(file);
        logger.logError("Rental refused");
        String content = Files.readString(file);

        assertTrue(content.contains("ERROR"));
        assertTrue(content.contains( "Rental refused"));
    }


}
