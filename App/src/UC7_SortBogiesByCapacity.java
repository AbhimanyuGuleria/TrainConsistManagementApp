import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// UC7 - Sort Bogies by Capacity (Comparator)
public class UC7_SortBogiesByCapacity {

    // Inner class to model a Bogie object
    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (capacity=" + capacity + ")";
        }
    }

    public static void main(String[] args) {

        System.out.println("=== UC7: Sort Bogies by Capacity (Comparator) ===");

        // Create a List of Bogie objects
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 64));
        bogies.add(new Bogie("First Class", 48));

        System.out.println("Before sorting: " + bogies);

        // Sort using Comparator.comparingInt() with lambda
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("After sorting by capacity (ascending): " + bogies);
    }
}
