package creational.builder;

// Director: defines the order of construction steps
public class Director {
    
    // Creates a standard, fully configured profile
    public UserProfile createStandardProfile(String username, int age) {
        return new UserProfile.UserProfileBuilder(username, age)
                .withEmail(username + "@example.com")
                .withPhone("555-1234")
                .setVerified(true)
                .build();
    }
    
    // Creates a minimal profile
    public UserProfile createMinimalProfile(String username, int age) {
        return new UserProfile.UserProfileBuilder(username, age)
                .build(); // Only mandatory fields are set
    }
}