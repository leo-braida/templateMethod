package com.templateMethod;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.spy;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class BaseLoggerTest {

    @Test
    @DisplayName("log() should throw IllegalArgumentException when message is null")
    void shouldThrowExceptionWhenMessageIsNull() {
        BaseLogger logger = spy(new ConsoleLogger());
        assertThrows(IllegalArgumentException.class, () -> logger.log(null));
    }

    @Test
    @DisplayName("log() should execute createHeader -> formatMessage -> writeOutput in order")
    void shouldExecuteMethodsInCorrectOrder() {
        BaseLogger logger = spy(new ConsoleLogger());

        assertDoesNotThrow(() -> logger.log("test"));

        InOrder inOrder = inOrder(logger);
        inOrder.verify(logger).createHeader();
        inOrder.verify(logger).formatMessage("test");
        inOrder.verify(logger).writeOutput("[LOG]: test");
    }
}
