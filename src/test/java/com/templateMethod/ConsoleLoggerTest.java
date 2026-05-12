package com.templateMethod;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsoleLoggerTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("formatMessage() should return the message unchanged")
    void shouldReturnMessageUnchanged() {
        ConsoleLogger logger = new ConsoleLogger();
        String result = logger.formatMessage("hello world");
        assertEquals("hello world", result);
    }

    @Test
    @DisplayName("writeOutput() should print formattedMessage to System.out")
    void shouldPrintToSystemOut() {
        ConsoleLogger logger = new ConsoleLogger();
        logger.writeOutput("[LOG]: test");
        assertEquals("[LOG]: test", outputStream.toString());
    }

    @Test
    @DisplayName("log() should output full formatted string to System.out")
    void shouldOutputFullFormattedString() {
        ConsoleLogger logger = new ConsoleLogger();
        logger.log("test message");
        assertEquals("[LOG]: test message", outputStream.toString());
    }
}
