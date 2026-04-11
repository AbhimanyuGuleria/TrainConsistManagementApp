package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// UC18 - Test: Linear Search for Bogie ID
public class UC18_LinearSearchBogieIDTest {

    // Inline linear search (mirrors UC18)
    private int linearSearch(String[] bogieIDs, String searchKey) {
        for (int i = 0; i < bogieIDs.length; i++) {
            if (bogieIDs[i].equals(searchKey)) return i;
        }
        return -1;
    }

    @Test
    void testFoundAtFirstIndex() {
        String[] ids = { "BG-101", "BG-202", "BG-303" };
        assertEquals(0, linearSearch(ids, "BG-101"), "BG-101 should be found at index 0");
    }

    @Test
    void testFoundAtLastIndex() {
        String[] ids = { "BG-101", "BG-202", "BG-303" };
        assertEquals(2, linearSearch(ids, "BG-303"), "BG-303 should be found at index 2");
    }

    @Test
    void testFoundInMiddle() {
        String[] ids = { "BG-203", "BG-101", "BG-450", "BG-312", "BG-089" };
        assertEquals(3, linearSearch(ids, "BG-312"), "BG-312 should be found at index 3");
    }

    @Test
    void testNotFoundReturnsMinusOne() {
        String[] ids = { "BG-101", "BG-202", "BG-303" };
        assertEquals(-1, linearSearch(ids, "BG-999"), "Missing ID should return -1");
    }

    @Test
    void testEmptyArrayReturnsMinusOne() {
        String[] ids = {};
        assertEquals(-1, linearSearch(ids, "BG-101"), "Empty array should return -1");
    }

    @Test
    void testSingleElementFound() {
        String[] ids = { "BG-555" };
        assertEquals(0, linearSearch(ids, "BG-555"), "Single matching element should return index 0");
    }

    @Test
    void testSingleElementNotFound() {
        String[] ids = { "BG-555" };
        assertEquals(-1, linearSearch(ids, "BG-001"), "Single non-matching element should return -1");
    }

    @Test
    void testSearchIsUnsortedCompatible() {
        // Deliberately unsorted — linear search must still find the element
        String[] ids = { "BG-560", "BG-089", "BG-312", "BG-101" };
        assertEquals(2, linearSearch(ids, "BG-312"), "Linear search should work on unsorted data");
    }
}

