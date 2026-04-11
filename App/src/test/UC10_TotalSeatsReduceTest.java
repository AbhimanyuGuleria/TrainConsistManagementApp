package test;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

// UC10 - Test: Count Total Seats Using reduce()
public class UC10_TotalSeatsReduceTest {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }

    private int totalSeats(List<Bogie> bogies) {
        return bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);
    }

    @Test
    void testTotalSeatsCorrectSum() {
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper",     72));
        bogies.add(new Bogie("AC Chair",    64));
        bogies.add(new Bogie("First Class", 48));
        bogies.add(new Bogie("Economy",     90));

        assertEquals(274, totalSeats(bogies), "Total seats should be 72+64+48+90 = 274");
    }

    @Test
    void testTotalSeatsOnEmptyListIsZero() {
        List<Bogie> empty = new ArrayList<>();
        assertEquals(0, totalSeats(empty), "Empty list should give total of 0");
    }

    @Test
    void testTotalSeatsWithSingleBogie() {
        List<Bogie> single = new ArrayList<>();
        single.add(new Bogie("Sleeper", 72));
        assertEquals(72, totalSeats(single), "Single bogie should return its own capacity");
    }

    @Test
    void testTotalSeatsWithZeroCapacityBogies() {
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Cargo A", 0));
        bogies.add(new Bogie("Cargo B", 0));
        assertEquals(0, totalSeats(bogies), "Zero-capacity bogies should sum to 0");
    }

    @Test
    void testTotalSeatsWithLargeList() {
        List<Bogie> bogies = new ArrayList<>();
        for (int i = 0; i < 100; i++) bogies.add(new Bogie("Bogie-" + i, 10));
        assertEquals(1000, totalSeats(bogies), "100 bogies x 10 each should total 1000");
    }
}

