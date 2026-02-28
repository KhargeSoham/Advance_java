package advancejava;

import java.util.Optional;

class Address {
    String city;

    public String getCityName() {
        return "Pune";
    }
}

class STUDENT12 {
    private Address add;

    public STUDENT12(Address add) {
        this.add = add;
    }

    public Address getAddress() {
        return add;
    }
}

public class nullpointerdemo {

    public static void main(String[] args) {
        // We initialize with null to simulate the potential issue
        STUDENT12 std = new STUDENT12(null); 
        
        System.out.println("--- Method 1: Defensive Null Check ---");
        // Safe way: Check if the returned object is null before calling methods on it
        Address addr = std.getAddress();
        if (addr != null) {
            String cityName = addr.getCityName();
            System.out.println("City Name: " + cityName);
        } else {
            System.out.println("Warning: Address is null. Cannot retrieve city name.");
        }

        System.out.println("\n--- Method 2: Modern Java Optional ---");
        // Modern 2026 approach: Use Optional to handle missing values gracefully
        String cityName = Optional.ofNullable(std.getAddress())
                                  .map(Address::getCityName)
                                  .orElse("Default City (Address Not Found)");
        
        System.out.println("Result: " + cityName);

        System.out.println("\n--- Method 3: Demonstrating the Exception ---");
        try {
            // This will still throw NPE because we are calling .getCityName() on null
            String errorName = std.getAddress().getCityName();
            System.out.println(errorName);
        } catch (NullPointerException e) {
            // In Java 17+, e.getMessage() provides a detailed "Helpful NullPointerException"
            System.out.println("Caught Expected Error: " + e.getMessage());
        }
    }
}
