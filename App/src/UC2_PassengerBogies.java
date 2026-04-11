import java.util.ArrayList;

// UC2 - Add Passenger Bogies to Train (ArrayList Operations)
public class UC2_PassengerBogies {

    public static void main(String[] args) {

        System.out.println("=== UC2: Add Passenger Bogies (ArrayList) ===");

        // Create an ArrayList for passenger bogies
        ArrayList<String> bogies = new ArrayList<>();

        // Add bogies using add()
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // Display the list after insertion
        System.out.println("Bogies after insertion: " + bogies);

        // Remove a bogie using remove()
        bogies.remove("AC Chair");
        System.out.println("Bogies after removing AC Chair: " + bogies);

        // Check existence using contains()
        boolean sleeperExists = bogies.contains("Sleeper");
        System.out.println("Does Sleeper exist? " + sleeperExists);

        // Final list state
        System.out.println("Final bogie list: " + bogies);
    }
}
