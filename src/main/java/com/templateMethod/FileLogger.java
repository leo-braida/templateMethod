package com.templateMethod;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileLogger extends BaseLogger {

    private final String filePath;

    public FileLogger(String filePath) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }
        this.filePath = filePath;
    }

    @Override
    protected String formatMessage(String message) {
        return "[FILE-ENTRY] " + message;
    }

    @Override
    protected void writeOutput(String formattedMessage) {
        try {
            Files.writeString(
                    Path.of(filePath),
                    formattedMessage + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to write to file: " + filePath, e);
        }
    }
}
