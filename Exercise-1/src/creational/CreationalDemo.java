package creational;

import creational.factory.*;
import creational.builder.*;
import utils.SimpleLogger;

public class CreationalDemo { // <--- THIS LINE WAS MISSING OR BROKEN

    private static final SimpleLogger logger = SimpleLogger.getInstance(); // <--- This field must be inside the class

    public static void run() {
        // All executable code must be inside this method, which is inside the class.
        System.out.println("\n=============================================");
        System.out.println("CREATIONAL PATTERN DEMOS");
        System.out.println("=============================================");
        
        // ---------------------------------------------------------------------
        // 1. FACTORY METHOD DEMO
        // ---------------------------------------------------------------------
        System.out.println("\n--- CREATIONAL 1: Factory Method (Document Creator) ---");
        
        DocumentCreator pdfCreator = new PdfCreator();
        System.out.println("ACTION: Using PDF Creator to process AnnualReport.");
        pdfCreator.processDocument("AnnualReport.pdf");
        
        // ---------------------------------------------------------------------
        // 2. BUILDER PATTERN DEMO
        // ---------------------------------------------------------------------
        System.out.println("\n--- CREATIONAL 2: Builder Pattern (User Profile Configurator) ---");
        
        Director director = new Director();
        
        // Profile 1: Standard, complex profile
        System.out.println("\nACTION: Building Standard Profile via Director.");
        UserProfile standardUser = director.createStandardProfile("AliceSmith", 35);
        logger.log("Built Standard Profile: " + standardUser);
        
        // Profile 2: Custom configuration
        System.out.println("\nACTION: Building Custom Profile via Builder directly.");
        try {
            UserProfile customUser = new UserProfile.UserProfileBuilder("Charlie", 45)
                                                    .setVerified(true)
                                                    .build();
            logger.log("Built Custom Profile: " + customUser);
        } catch (IllegalArgumentException e) {
             System.err.println("ERROR: Failed to build profile - " + e.getMessage());
        }
    }
} // <--- END OF CLASS