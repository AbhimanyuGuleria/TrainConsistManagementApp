package test;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;

// UC13 - Test: Performance Comparison (Loops vs Streams)
public class UC13_PerformanceComparisonTest {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }

    private List<Bogie> filterWithLoop(List<Bogie> bogies, int threshold) {
        List<Bogie> result = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > threshold) result.add(b);
        }
        return result;
    }

    private List<Bogie> filterWithStream(List<Bogie> bogies, int threshold) {
        return bogies.stream()
                .filter(b -> b.capacity > threshold)
                .collect(Collectors.toList());
    }

    private List<Bogie> buildDataset(int size) {
        List<Bogie> list = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            list.add(new Bogie("Bogie-" + i, (i % 100) + 10));
        }
        return list;
    }

    @Test
    void testLoopAndStreamProduceSameSizeResult() {
        List<Bogie> bogies = buildDataset(1000);
        assertEquals(
                filterWithLoop(bogies, 60).size(),
                filterWithStream(bogies, 60).size(),
                "Loop and stream filters must produce same result size"
        );
    }

    @Test
    void testLoopFilterCorrectCount() {
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("A", 70));
        bogies.add(new Bogie("B", 50));
        bogies.add(new Bogie("C", 80));

        List<Bogie> result = filterWithLoop(bogies, 60);
        assertEquals(2, result.size(), "Loop should return 2 bogies above threshold");
    }

    @Test
    void testStreamFilterCorrectCount() {
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("A", 70));
        bogies.add(new Bogie("B", 50));
        bogies.add(new Bogie("C", 80));

        List<Bogie> result = filterWithStream(bogies, 60);
        assertEquals(2, result.size(), "Stream should return 2 bogies above threshold");
    }

    @Test
    void testLoopTimingCompletes() {
        List<Bogie> bogies = buildDataset(50_000);
        long start = System.nanoTime();
        filterWithLoop(bogies, 60);
        long elapsed = System.nanoTime() - start;
        assertTrue(elapsed > 0, "Elapsed loop time should be measurable (> 0 ns)");
    }

    @Test
    void testStreamTimingCompletes() {
        List<Bogie> bogies = buildDataset(50_000);
        long start = System.nanoTime();
        filterWithStream(bogies, 60);
        long elapsed = System.nanoTime() - start;
        assertTrue(elapsed > 0, "Elapsed stream time should be measurable (> 0 ns)");
    }

    @Test
    void testBothReturnEmptyOnNoMatch() {
        List<Bogie> bogies = buildDataset(100);
        assertTrue(filterWithLoop(bogies,   200).isEmpty(), "Loop: no match above 200");
        assertTrue(filterWithStream(bogies, 200).isEmpty(), "Stream: no match above 200");
    }
}
