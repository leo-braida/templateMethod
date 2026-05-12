package com.templateMethod;

public class ConsoleLogger extends BaseLogger {

    public ConsoleLogger() {
    }

    @Override
    protected String formatMessage(String message) {
        return message;
    }

    @Override
    protected void writeOutput(String formattedMessage) {
        System.out.print(formattedMessage);
    }
}
