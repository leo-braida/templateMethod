package com.templateMethod;

public abstract class BaseLogger {

    public final void log(String message) {
        if (message == null) {
            throw new IllegalArgumentException("Message cannot be null");
        }
        String header = createHeader();
        String formattedMessage = formatMessage(message);
        String result = header + formattedMessage;
        writeOutput(result);
    }

    protected String createHeader() {
        return "[LOG]: ";
    }

    protected abstract String formatMessage(String message);

    protected abstract void writeOutput(String formattedMessage);
}
