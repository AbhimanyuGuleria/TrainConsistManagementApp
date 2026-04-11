package main;

import java.util.Arrays;

// UC19 - Binary Search for Bogie ID (Optimized Searching)
public class UC19_BinarySearchBogieID {

    // Reusable binary search — returns index or -1 if not found
    // PRECONDITION: array must be sorted in ascending order
    public static int binarySearch(String[] bogieIDs, String searchKey) {
        int low  = 0;
        int high = bogieIDs.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = searchKey.compareTo(bogieIDs[mid]);

            if (cmp == 0) {
                return mid;       // Exact match
            } else if (cmp > 0) {
                low = mid + 1;    // Key is greater → search right half
            } else {
                high = mid - 1;   // Key is smaller → search left half
            }
        }
        return -1; // Not found
    }

    public static void main(String[] args) {
        System.out.println("=== UC19: Binary Search for Bogie ID ===");

        // MUST be sorted (precondition for binary search)
        String[] bogieIDs = { "BG-089", "BG-101", "BG-203", "BG-312", "BG-450", "BG-560" };

        System.out.println("Sorted Bogie IDs: " + Arrays.toString(bogieIDs));

        // Search existing ID
        String searchKey = "BG-312";
        int index = binarySearch(bogieIDs, searchKey);
        System.out.println("\nSearching for: " + searchKey);
        System.out.println(index != -1 ? "FOUND at index " + index + "." : "NOT FOUND.");

        // Search missing ID
        String missingKey = "BG-999";
        int missingIndex = binarySearch(bogieIDs, missingKey);
        System.out.println("\nSearching for: " + missingKey);
        System.out.println(missingIndex != -1 ? "FOUND at index " + missingIndex + "." : "NOT FOUND.");

        System.out.println("\nAlgorithm: Binary Search | Complexity: O(log n) | Sorted data required.");
    }
}

