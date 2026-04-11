import java.util.HashMap;
import java.util.Map;

// UC6 - Map Bogie to Capacity (HashMap)
public class UC6_BogieCapacityMap {

    public static void main(String[] args) {

        System.out.println("=== UC6: Bogie-Capacity Mapping (HashMap) ===");

        // Create a HashMap to map bogie name -> seating capacity
        Map<String, Integer> bogieCapacity = new HashMap<>();

        // Insert bogie-capacity pairs using put()
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 64);
        bogieCapacity.put("First Class", 48);

        System.out.println("Bogie capacity map created.");

        // Iterate over map entries using entrySet()
        System.out.println("\nBogie Capacities:");
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println("  " + entry.getKey() + " --> " + entry.getValue() + " seats");
        }

        // Fast lookup using key
        System.out.println("\nCapacity of Sleeper bogie: " + bogieCapacity.get("Sleeper"));
    }
}
