package main;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// UC13 - Performance Comparison: Loops vs Streams
public class UC13_PerformanceComparison {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }

    public static List<Bogie> filterWithLoop(List<Bogie> bogies, int threshold) {
        List<Bogie> result = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > threshold) result.add(b);
        }
        return result;
    }

    public static List<Bogie> filterWithStream(List<Bogie> bogies, int threshold) {
        return bogies.stream()
                .filter(b -> b.capacity > threshold)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println("=== UC13: Performance Comparison (Loops vs Streams) ===");

        // Build large dataset
        List<Bogie> bogies = new ArrayList<>();
        for (int i = 1; i <= 100_000; i++) {
            bogies.add(new Bogie("Bogie-" + i, (i % 100) + 10));
        }
        System.out.println("Dataset size: " + bogies.size() + " bogies");

        // Loop-based filtering
        long loopStart = System.nanoTime();
        List<Bogie> loopResult = filterWithLoop(bogies, 60);
        long loopTime = System.nanoTime() - loopStart;

        System.out.println("\n[Loop-Based Filtering]");
        System.out.println("  Matched: " + loopResult.size() + " bogies");
        System.out.println("  Time   : " + loopTime + " ns (" + (loopTime / 1_000_000) + " ms)");

        // Stream-based filtering
        long streamStart = System.nanoTime();
        List<Bogie> streamResult = filterWithStream(bogies, 60);
        long streamTime = System.nanoTime() - streamStart;

        System.out.println("\n[Stream-Based Filtering]");
        System.out.println("  Matched: " + streamResult.size() + " bogies");
        System.out.println("  Time   : " + streamTime + " ns (" + (streamTime / 1_000_000) + " ms)");

        System.out.println("\nNote: Both produce identical results; performance varies with JVM warmup.");
    }
}

