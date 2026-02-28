package advancejava;


class InvalidAgeException extends RuntimeException {
    private static final long serialVersionUID = 1L; 
    public InvalidAgeException(String message) {
        super(message);
    }
}


class VoterRegistration {
    public void validateAge(int age) {
        if (age < 18) {
            throw new InvalidAgeException("Access Denied: Age " + age + " is below the legal limit of 18.");
        } else {
            System.out.println("Validation successful! You are eligible to register.");
        }
    }
}


public class agevalidation {
    public static void main(String[] args) {
        VoterRegistration registration = new VoterRegistration();

        try {
            System.out.println("Checking age eligibility for: 16");
            registration.validateAge(16); 
        } catch (InvalidAgeException e) {
            
            System.out.println("Exception Caught: " + e.getMessage());
        }

        System.out.println("\nChecking age eligibility for: 20");
        registration.validateAge(20);
    }
}
