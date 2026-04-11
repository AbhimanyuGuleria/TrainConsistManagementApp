package main;

// UC14 - Handle Invalid Bogie Capacity (Custom Checked Exception)
public class UC14_InvalidBogieCapacity {

    // Custom checked exception
    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    // PassengerBogie validates capacity in constructor
    static class PassengerBogie {
        String name;
        int capacity;

        PassengerBogie(String name, int capacity) throws InvalidCapacityException {
            if (capacity <= 0) {
                throw new InvalidCapacityException(
                        "Invalid capacity [" + capacity + "] for bogie '" + name + "'. Must be > 0."
                );
            }
            this.name     = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (capacity=" + capacity + ")";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== UC14: Handle Invalid Bogie Capacity ===");

        // Valid bogie
        System.out.println("\n-- Valid bogie (capacity=72) --");
        try {
            PassengerBogie b = new PassengerBogie("Sleeper", 72);
            System.out.println("Created: " + b);
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Invalid: zero capacity
        System.out.println("\n-- Invalid bogie (capacity=0) --");
        try {
            PassengerBogie b = new PassengerBogie("Ghost Car", 0);
            System.out.println("Created: " + b);
        } catch (InvalidCapacityException e) {
            System.out.println("Caught InvalidCapacityException: " + e.getMessage());
        }

        // Invalid: negative capacity
        System.out.println("\n-- Invalid bogie (capacity=-5) --");
        try {
            PassengerBogie b = new PassengerBogie("Broken Car", -5);
            System.out.println("Created: " + b);
        } catch (InvalidCapacityException e) {
            System.out.println("Caught InvalidCapacityException: " + e.getMessage());
        }

        System.out.println("\nApplication continues safely.");
    }
}

