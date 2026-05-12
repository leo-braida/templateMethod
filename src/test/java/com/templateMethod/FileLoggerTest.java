package com.templateMethod;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileLoggerTest {

    @Test
    @DisplayName("constructor should throw when filePath is null")
    void shouldThrowWhenFilePathIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new FileLogger(null));
    }

    @Test
    @DisplayName("constructor should throw when filePath is blank")
    void shouldThrowWhenFilePathIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new FileLogger("  "));
    }

    @Test
    @DisplayName("constructor should throw when filePath is empty")
    void shouldThrowWhenFilePathIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new FileLogger(""));
    }

    @Test
    @DisplayName("formatMessage() should wrap message with file indicator")
    void shouldWrapMessageWithFileEntry(@TempDir Path tempDir) {
        FileLogger logger = new FileLogger(tempDir.resolve("test.log").toString());
        String result = logger.formatMessage("test content");
        assertEquals("[FILE-ENTRY] test content", result);
    }

    @Test
    @DisplayName("writeOutput() should append formattedMessage to file")
    void shouldAppendToFile(@TempDir Path tempDir) {
        Path logFile = tempDir.resolve("test.log");
        FileLogger logger = new FileLogger(logFile.toString());
        logger.writeOutput("[LOG]: test");

        assertTrue(Files.exists(logFile));
        assertDoesNotThrow(() -> {
            String content = Files.readString(logFile);
            assertEquals("[LOG]: test" + System.lineSeparator(), content);
        });
    }

    @Test
    @DisplayName("log() should write full formatted entry to file")
    void shouldWriteFullFormattedEntryToFile(@TempDir Path tempDir) {
        Path logFile = tempDir.resolve("output.log");
        FileLogger logger = new FileLogger(logFile.toString());
        logger.log("hello");

        assertTrue(Files.exists(logFile));
        assertDoesNotThrow(() -> {
            String content = Files.readString(logFile);
            assertEquals("[LOG]: [FILE-ENTRY] hello" + System.lineSeparator(), content);
        });
    }

    @Test
    @DisplayName("log() should append multiple entries to file")
    void shouldAppendMultipleEntries(@TempDir Path tempDir) throws IOException {
        Path logFile = tempDir.resolve("multi.log");
        FileLogger logger = new FileLogger(logFile.toString());

        logger.log("first");
        logger.log("second");

        String content = Files.readString(logFile);
        String expected = "[LOG]: [FILE-ENTRY] first" + System.lineSeparator()
                + "[LOG]: [FILE-ENTRY] second" + System.lineSeparator();
        assertEquals(expected, content);
    }
}
