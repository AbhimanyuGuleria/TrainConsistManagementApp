import java.util.LinkedHashSet;
import java.util.Set;

// UC5 - Preserve Insertion Order of Bogies (LinkedHashSet)
public class UC5_InsertionOrderBogies {

    public static void main(String[] args) {

        System.out.println("=== UC5: Insertion Order Bogies (LinkedHashSet) ===");

        // Create a LinkedHashSet to maintain insertion order with uniqueness
        Set<String> formation = new LinkedHashSet<>();

        // Attach bogies in order
        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");

        // Attempt to add a duplicate
        boolean result = formation.add("Sleeper");
        System.out.println("Attempted to add duplicate 'Sleeper'. Was it added? " + result);

        // Display final formation - order is preserved, duplicates excluded
        System.out.println("Train formation (insertion order preserved): " + formation);
        System.out.println("Total bogies in formation: " + formation.size());
    }
}
