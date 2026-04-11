package main;

import java.util.Arrays;

// UC17 - Sort Bogie Names Using Arrays.sort()
public class UC17_ArraysSortBogieNames {

    // Reusable: sort and return a copy (non-destructive)
    public static String[] sortedCopy(String[] names) {
        String[] copy = Arrays.copyOf(names, names.length);
        Arrays.sort(copy);
        return copy;
    }

    public static void main(String[] args) {
        System.out.println("=== UC17: Sort Bogie Names (Arrays.sort) ===");

        String[] bogieNames = { "Sleeper", "AC Chair", "Guard", "Engine", "First Class", "Cargo", "Pantry" };

        System.out.println("Before sorting: " + Arrays.toString(bogieNames));

        Arrays.sort(bogieNames);

        System.out.println("After sorting (alphabetical): " + Arrays.toString(bogieNames));
        System.out.println("\nAlgorithm: Arrays.sort() | Complexity: O(n log n) | No manual swaps used.");
    }
}

