package main;

// UC18 - Linear Search for Bogie ID (Array-Based Searching)
public class UC18_LinearSearchBogieID {

    // Reusable linear search method — returns index or -1 if not found
    public static int linearSearch(String[] bogieIDs, String searchKey) {
        for (int i = 0; i < bogieIDs.length; i++) {
            if (bogieIDs[i].equals(searchKey)) {
                return i; // Early termination on match
            }
        }
        return -1; // Not found
    }

    public static void main(String[] args) {
        System.out.println("=== UC18: Linear Search for Bogie ID ===");

        // Unsorted array of bogie IDs
        String[] bogieIDs = { "BG-203", "BG-101", "BG-450", "BG-312", "BG-089", "BG-560" };

        System.out.print("Bogie IDs in train: ");
        for (String id : bogieIDs) System.out.print(id + " ");
        System.out.println();

        // Search for an existing bogie
        String searchKey = "BG-312";
        int index = linearSearch(bogieIDs, searchKey);
        System.out.println("\nSearching for: " + searchKey);
        if (index != -1) {
            System.out.println("FOUND at index " + index + ".");
        } else {
            System.out.println("NOT FOUND.");
        }

        // Search for a non-existent bogie
        String missingKey = "BG-999";
        int missingIndex = linearSearch(bogieIDs, missingKey);
        System.out.println("\nSearching for: " + missingKey);
        System.out.println(missingIndex != -1 ? "FOUND at index " + missingIndex + "." : "NOT FOUND.");

        System.out.println("\nAlgorithm: Linear Search | Complexity: O(n) | Works on unsorted data.");
    }
}

