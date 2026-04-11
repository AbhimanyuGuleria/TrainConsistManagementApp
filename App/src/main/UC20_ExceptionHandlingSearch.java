package main;

import java.util.ArrayList;
import java.util.List;

// UC20 - Exception Handling During Search Operations
public class UC20_ExceptionHandlingSearch {

    // Reusable search method with defensive state validation
    public static int searchBogie(List<String> bogies, String searchKey) {
        // Fail-fast: throw immediately if consist is empty
        if (bogies == null || bogies.isEmpty()) {
            throw new IllegalStateException(
                    "Cannot perform search: Train consist has no bogies loaded!"
            );
        }

        for (int i = 0; i < bogies.size(); i++) {
            if (bogies.get(i).equals(searchKey)) return i;
        }
        return -1; // Not found
    }

    public static void main(String[] args) {
        System.out.println("=== UC20: Exception Handling During Search Operations ===");

        // --- Attempt 1: Empty consist ---
        System.out.println("\n-- Attempt 1: Search on empty consist --");
        List<String> bogies = new ArrayList<>();
        try {
            int result = searchBogie(bogies, "BG-101");
            System.out.println("Found at index: " + result);
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        }

        // --- Attempt 2: Populated consist, key found ---
        System.out.println("\n-- Attempt 2: Search after loading bogies --");
        bogies.add("BG-101");
        bogies.add("BG-202");
        bogies.add("BG-303");
        try {
            int result = searchBogie(bogies, "BG-202");
            System.out.println(result != -1
                    ? "BG-202 FOUND at index " + result + "."
                    : "BG-202 NOT FOUND.");
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        }

        // --- Attempt 3: Populated consist, key missing ---
        System.out.println("\n-- Attempt 3: Search for non-existent bogie --");
        try {
            int result = searchBogie(bogies, "BG-999");
            System.out.println(result != -1
                    ? "BG-999 FOUND at index " + result + "."
                    : "BG-999 NOT FOUND in consist.");
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        }

        System.out.println("\nApplication continues safely after all exception handling.");
    }
}

