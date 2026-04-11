import java.util.LinkedList;

// UC4 - Maintain Ordered Bogie Consist (LinkedList)
public class UC4_OrderedBogieConsist {

    public static void main(String[] args) {

        System.out.println("=== UC4: Ordered Bogie Consist (LinkedList) ===");

        // Create a LinkedList for ordered train consist
        LinkedList<String> consist = new LinkedList<>();

        // Add bogies using addLast (default) and addFirst
        consist.add("Engine");
        consist.add("Sleeper");
        consist.add("AC");
        consist.add("Cargo");
        consist.add("Guard");

        System.out.println("Initial consist: " + consist);

        // Insert Pantry Car at position 2 (middle insertion)
        consist.add(2, "Pantry Car");
        System.out.println("After inserting Pantry Car at position 2: " + consist);

        // Remove first and last bogie
        consist.removeFirst();
        System.out.println("After removing first bogie: " + consist);

        consist.removeLast();
        System.out.println("After removing last bogie: " + consist);

        // Display final ordered consist
        System.out.println("Final train consist: " + consist);
    }
}