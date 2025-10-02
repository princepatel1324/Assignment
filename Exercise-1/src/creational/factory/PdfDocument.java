package creational.factory;

import utils.SimpleLogger;

// Concrete Product
public class PdfDocument implements Document {
    private final SimpleLogger logger = SimpleLogger.getInstance();
    private final String name;

    public PdfDocument(String name) {
        this.name = name;
    }

    @Override
    public void open() {
        logger.log("Opening PDF document: " + name);
    }

    @Override
    public void close() {
        logger.log("Closing PDF document: " + name);
    }
}