package creational.factory;

// Creator (Abstract Class defining the Factory Method)
public abstract class DocumentCreator {

    // The factory method (Defines the interface for creating the product)
    public abstract Document createDocument(String name);
    
    // A method to demonstrate usage of the factory method
    public void processDocument(String name) {
        Document doc = createDocument(name); // Factory Method call
        doc.open();
        // Imagine complex logic here...
        doc.close();
    }
}