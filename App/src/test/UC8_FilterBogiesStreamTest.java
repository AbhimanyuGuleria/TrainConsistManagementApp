package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

// UC8 - Test: Filter Passenger Bogies Using Streams
public class UC8_FilterBogiesStreamTest {

    // Inline Bogie class (mirrors UC8)
    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }

    private List<Bogie> bogies;

    @BeforeEach
    void setUp() {
        bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 64));
        bogies.add(new Bogie("First Class", 48));
        bogies.add(new Bogie("Economy", 90));
    }

    @Test
    void testFilterReturnsOnlyBogiesAboveThreshold() {
        List<Bogie> result = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(java.util.stream.Collectors.toList());

        assertEquals(3, result.size(), "Should return 3 bogies with capacity > 60");
    }

    @Test
    void testFilterExcludesBelowThreshold() {
        List<Bogie> result = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(java.util.stream.Collectors.toList());

        boolean hasFirstClass = result.stream().anyMatch(b -> b.name.equals("First Class"));
        assertFalse(hasFirstClass, "First Class (48) should be excluded");
    }

    @Test
    void testFilterWithHighThresholdReturnsEmpty() {
        List<Bogie> result = bogies.stream()
                .filter(b -> b.capacity > 100)
                .collect(java.util.stream.Collectors.toList());

        assertTrue(result.isEmpty(), "No bogies should match capacity > 100");
    }

    @Test
    void testFilterWithLowThresholdReturnsAll() {
        List<Bogie> result = bogies.stream()
                .filter(b -> b.capacity > 0)
                .collect(java.util.stream.Collectors.toList());

        assertEquals(4, result.size(), "All bogies should match capacity > 0");
    }

    @Test
    void testFilterOnEmptyListReturnsEmpty() {
        List<Bogie> empty = new ArrayList<>();
        List<Bogie> result = empty.stream()
                .filter(b -> b.capacity > 60)
                .collect(java.util.stream.Collectors.toList());

        assertTrue(result.isEmpty(), "Filtering empty list should return empty list");
    }

    @Test
    void testFilterDoesNotModifyOriginalList() {
        bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(java.util.stream.Collectors.toList());

        assertEquals(4, bogies.size(), "Original list should remain unchanged after stream filtering");
    }
}
