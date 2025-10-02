package creational.builder;

// The complex Product class
public class UserProfile {
    private final String username;      // Mandatory
    private final int age;              // Mandatory
    private final String email;         // Optional
    private final String phone;         // Optional
    private final boolean isVerified;   // Optional

    // Private constructor: forcing object creation via the Builder
    private UserProfile(UserProfileBuilder builder) {
        this.username = builder.username;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
        this.isVerified = builder.isVerified;
    }

    @Override
    public String toString() {
        return "Profile [User: " + username + ", Age: " + age + 
               ", Email: " + (email != null ? email : "N/A") + 
               ", Verified: " + isVerified + "]";
    }

    // --- INNER CLASS: The Builder ---
    // A static nested class is typically used to implement the Builder
    public static class UserProfileBuilder {
        // Mandatory parameters (must be passed to the builder constructor)
        private final String username;
        private final int age;

        // Optional parameters (set via fluent methods)
        private String email = null;
        private String phone = null;
        private boolean isVerified = false;

        public UserProfileBuilder(String username, int age) {
            // Gold Standard: Basic Validation
            if (username == null || age <= 0) {
                 throw new IllegalArgumentException("Username and Age are mandatory and must be valid.");
            }
            this.username = username;
            this.age = age;
        }

        // Fluent setters for optional fields, returning the builder instance
        public UserProfileBuilder withEmail(String email) {
            this.email = email;
            return this;
        }

        public UserProfileBuilder withPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public UserProfileBuilder setVerified(boolean isVerified) {
            this.isVerified = isVerified;
            return this;
        }

        // The build method: constructs and returns the final Product
        public UserProfile build() {
            return new UserProfile(this);
        }
    }
}