import java.util.HashSet;
import java.util.Set;

// UC3 - Track Unique Bogie IDs (HashSet)
public class UC3_UniqueBogieIDs {

    public static void main(String[] args) {

        System.out.println("=== UC3: Unique Bogie IDs (HashSet) ===");

        // Create a HashSet to store unique bogie IDs
        Set<String> bogieIDs = new HashSet<>();

        // Add bogie IDs
        bogieIDs.add("BG-101");
        bogieIDs.add("BG-102");
        bogieIDs.add("BG-103");

        // Attempt to add a duplicate - will be ignored automatically
        boolean added = bogieIDs.add("BG-101");
        System.out.println("Attempted to add duplicate BG-101. Was it added? " + added);

        // Display unique IDs
        System.out.println("Unique Bogie IDs in train: " + bogieIDs);
        System.out.println("Total unique bogies: " + bogieIDs.size());
    }
}
