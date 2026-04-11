package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;

// UC9 - Test: Group Bogies by Type
public class UC9_GroupBogiesByTypeTest {

    static class Bogie {
        String name;
        String type;
        int capacity;

        Bogie(String name, String type, int capacity) {
            this.name = name;
            this.type = type;
            this.capacity = capacity;
        }
    }

    private List<Bogie> bogies;

    @BeforeEach
    void setUp() {
        bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper",     "Passenger", 72));
        bogies.add(new Bogie("AC Chair",    "Passenger", 64));
        bogies.add(new Bogie("Cargo A",     "Goods",      0));
        bogies.add(new Bogie("First Class", "Passenger", 48));
        bogies.add(new Bogie("Cargo B",     "Goods",      0));
    }

    private Map<String, List<Bogie>> group() {
        return bogies.stream().collect(Collectors.groupingBy(b -> b.type));
    }

    @Test
    void testGroupProducesTwoCategories() {
        Map<String, List<Bogie>> result = group();
        assertEquals(2, result.size(), "Should produce 2 groups: Passenger and Goods");
    }

    @Test
    void testPassengerGroupHasThreeBogies() {
        Map<String, List<Bogie>> result = group();
        assertEquals(3, result.get("Passenger").size(), "Passenger group should have 3 bogies");
    }

    @Test
    void testGoodsGroupHasTwoBogies() {
        Map<String, List<Bogie>> result = group();
        assertEquals(2, result.get("Goods").size(), "Goods group should have 2 bogies");
    }

    @Test
    void testGroupContainsCorrectKeys() {
        Map<String, List<Bogie>> result = group();
        assertTrue(result.containsKey("Passenger"), "Map should contain key 'Passenger'");
        assertTrue(result.containsKey("Goods"),     "Map should contain key 'Goods'");
    }

    @Test
    void testEmptyListProducesEmptyMap() {
        List<Bogie> empty = new ArrayList<>();
        Map<String, List<Bogie>> result = empty.stream()
                .collect(Collectors.groupingBy(b -> b.type));
        assertTrue(result.isEmpty(), "Empty input should produce empty grouped map");
    }

    @Test
    void testSingleTypeGrouping() {
        List<Bogie> singleType = new ArrayList<>();
        singleType.add(new Bogie("Sleeper",  "Passenger", 72));
        singleType.add(new Bogie("AC Chair", "Passenger", 64));

        Map<String, List<Bogie>> result = singleType.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        assertEquals(1, result.size(), "All same type should produce 1 group");
        assertEquals(2, result.get("Passenger").size());
    }
}
