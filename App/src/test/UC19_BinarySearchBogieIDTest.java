package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// UC19 - Test: Binary Search for Bogie ID
public class UC19_BinarySearchBogieIDTest {

    // Inline binary search (mirrors UC19)
    private int binarySearch(String[] bogieIDs, String searchKey) {
        int low  = 0;
        int high = bogieIDs.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = searchKey.compareTo(bogieIDs[mid]);

            if (cmp == 0)       return mid;
            else if (cmp > 0)   low  = mid + 1;
            else                high = mid - 1;
        }
        return -1;
    }

    @Test
    void testFoundAtMiddleIndex() {
        String[] ids = { "BG-089", "BG-101", "BG-203", "BG-312", "BG-450", "BG-560" };
        assertEquals(3, binarySearch(ids, "BG-312"), "BG-312 should be found at index 3");
    }

    @Test
    void testFoundAtFirstIndex() {
        String[] ids = { "BG-089", "BG-101", "BG-203" };
        assertEquals(0, binarySearch(ids, "BG-089"), "BG-089 should be found at index 0");
    }

    @Test
    void testFoundAtLastIndex() {
        String[] ids = { "BG-089", "BG-101", "BG-203" };
        assertEquals(2, binarySearch(ids, "BG-203"), "BG-203 should be found at last index");
    }

    @Test
    void testNotFoundReturnsMinusOne() {
        String[] ids = { "BG-089", "BG-101", "BG-203", "BG-312" };
        assertEquals(-1, binarySearch(ids, "BG-999"), "Missing key should return -1");
    }

    @Test
    void testEmptyArrayReturnsMinusOne() {
        String[] ids = {};
        assertEquals(-1, binarySearch(ids, "BG-101"), "Empty array should return -1");
    }

    @Test
    void testSingleElementFound() {
        String[] ids = { "BG-101" };
        assertEquals(0, binarySearch(ids, "BG-101"), "Single matching element at index 0");
    }

    @Test
    void testSingleElementNotFound() {
        String[] ids = { "BG-101" };
        assertEquals(-1, binarySearch(ids, "BG-999"), "Non-matching single element should return -1");
    }

    @Test
    void testTwoElementsFirstMatch() {
        String[] ids = { "BG-101", "BG-202" };
        assertEquals(0, binarySearch(ids, "BG-101"));
    }

    @Test
    void testTwoElementsSecondMatch() {
        String[] ids = { "BG-101", "BG-202" };
        assertEquals(1, binarySearch(ids, "BG-202"));
    }

    @Test
    void testSearchKeyBelowAllElements() {
        String[] ids = { "BG-200", "BG-300", "BG-400" };
        assertEquals(-1, binarySearch(ids, "BG-001"), "Key below all elements should return -1");
    }
}

