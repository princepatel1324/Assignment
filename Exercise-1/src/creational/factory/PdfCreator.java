package creational.factory;

// Concrete Creator (implements the factory method to return a specific product)
public class PdfCreator extends DocumentCreator {

    @Override
    public Document createDocument(String name) {
        return new PdfDocument(name);
    }
}