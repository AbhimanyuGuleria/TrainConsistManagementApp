package test;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

// UC20 - Test: Exception Handling During Search Operations
public class UC20_ExceptionHandlingSearchTest {

    // Inline searchBogie (mirrors UC20)
    private int searchBogie(List<String> bogies, String searchKey) {
        if (bogies == null || bogies.isEmpty()) {
            throw new IllegalStateException(
                    "Cannot perform search: Train consist has no bogies loaded!"
            );
        }
        for (int i = 0; i < bogies.size(); i++) {
            if (bogies.get(i).equals(searchKey)) return i;
        }
        return -1;
    }

    @Test
    void testEmptyListThrowsIllegalStateException() {
        List<String> bogies = new ArrayList<>();
        assertThrows(IllegalStateException.class,
                () -> searchBogie(bogies, "BG-101"),
                "Empty consist should throw IllegalStateException"
        );
    }

    @Test
    void testNullListThrowsIllegalStateException() {
        assertThrows(IllegalStateException.class,
                () -> searchBogie(null, "BG-101"),
                "Null consist should throw IllegalStateException"
        );
    }

    @Test
    void testExceptionMessageIsDescriptive() {
        List<String> bogies = new ArrayList<>();
        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> searchBogie(bogies, "BG-101")
        );
        assertTrue(ex.getMessage().contains("no bogies"),
                "Exception message should describe the empty state");
    }

    @Test
    void testFoundAtFirstIndex() {
        List<String> bogies = new ArrayList<>(List.of("BG-101", "BG-202", "BG-303"));
        assertEquals(0, searchBogie(bogies, "BG-101"), "BG-101 should be at index 0");
    }

    @Test
    void testFoundAtLastIndex() {
        List<String> bogies = new ArrayList<>(List.of("BG-101", "BG-202", "BG-303"));
        assertEquals(2, searchBogie(bogies, "BG-303"), "BG-303 should be at index 2");
    }

    @Test
    void testFoundInMiddle() {
        List<String> bogies = new ArrayList<>(List.of("BG-101", "BG-202", "BG-303"));
        assertEquals(1, searchBogie(bogies, "BG-202"), "BG-202 should be at index 1");
    }

    @Test
    void testNotFoundReturnsMinusOne() {
        List<String> bogies = new ArrayList<>(List.of("BG-101", "BG-202", "BG-303"));
        assertEquals(-1, searchBogie(bogies, "BG-999"),
                "Non-existent key should return -1");
    }

    @Test
    void testNoExceptionWhenBogiesExist() {
        List<String> bogies = new ArrayList<>(List.of("BG-101"));
        assertDoesNotThrow(() -> searchBogie(bogies, "BG-101"),
                "Populated consist should not throw any exception");
    }

    @Test
    void testSearchAfterAddingBogiesToPreviouslyEmptyList() {
        List<String> bogies = new ArrayList<>();

        // First confirm exception when empty
        assertThrows(IllegalStateException.class, () -> searchBogie(bogies, "BG-101"));

        // Then add bogies and confirm search works
        bogies.add("BG-101");
        bogies.add("BG-202");
        assertDoesNotThrow(() -> searchBogie(bogies, "BG-101"),
                "After adding bogies, search should succeed without exception");
    }
}

