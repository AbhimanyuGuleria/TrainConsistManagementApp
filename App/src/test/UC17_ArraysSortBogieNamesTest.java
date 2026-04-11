package test;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

// UC17 - Test: Sort Bogie Names Using Arrays.sort()
public class UC17_ArraysSortBogieNamesTest {

    private String[] sortedCopy(String[] input) {
        String[] copy = Arrays.copyOf(input, input.length);
        Arrays.sort(copy);
        return copy;
    }

    @Test
    void testSortedAlphabetically() {
        String[] names  = { "Sleeper", "AC Chair", "Guard", "Engine" };
        String[] sorted = sortedCopy(names);
        assertArrayEquals(new String[]{ "AC Chair", "Engine", "Guard", "Sleeper" }, sorted);
    }

    @Test
    void testAlreadySortedArrayUnchanged() {
        String[] names  = { "AC Chair", "Engine", "Guard", "Sleeper" };
        String[] sorted = sortedCopy(names);
        assertArrayEquals(new String[]{ "AC Chair", "Engine", "Guard", "Sleeper" }, sorted);
    }

    @Test
    void testSingleElement() {
        String[] names  = { "Pantry" };
        String[] sorted = sortedCopy(names);
        assertArrayEquals(new String[]{ "Pantry" }, sorted);
    }

    @Test
    void testEmptyArray() {
        String[] names  = {};
        String[] sorted = sortedCopy(names);
        assertArrayEquals(new String[]{}, sorted);
    }

    @Test
    void testOriginalArrayIsNotModifiedByHelper() {
        String[] original = { "Sleeper", "AC Chair", "Guard" };
        String[] backup   = Arrays.copyOf(original, original.length);
        sortedCopy(original);
        assertArrayEquals(backup, original, "sortedCopy should not modify the original array");
    }

    @Test
    void testFirstElementIsLexicographicallySmallest() {
        String[] names  = { "Sleeper", "Cargo", "AC Chair", "Engine" };
        String[] sorted = sortedCopy(names);
        assertEquals("AC Chair", sorted[0], "AC Chair should be first alphabetically");
    }

    @Test
    void testLastElementIsLexicographicallyLargest() {
        String[] names  = { "Sleeper", "Cargo", "AC Chair", "Engine" };
        String[] sorted = sortedCopy(names);
        assertEquals("Sleeper", sorted[sorted.length - 1], "Sleeper should be last alphabetically");
    }
}
