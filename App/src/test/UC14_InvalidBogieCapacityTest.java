package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// UC14 - Test: Handle Invalid Bogie Capacity
public class UC14_InvalidBogieCapacityTest {

    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) { super(message); }
    }

    static class PassengerBogie {
        String name;
        int capacity;

        PassengerBogie(String name, int capacity) throws InvalidCapacityException {
            if (capacity <= 0) {
                throw new InvalidCapacityException(
                        "Invalid capacity [" + capacity + "] for bogie '" + name + "'. Must be > 0."
                );
            }
            this.name     = name;
            this.capacity = capacity;
        }
    }

    @Test
    void testValidCapacityCreatesBogie() throws InvalidCapacityException {
        PassengerBogie b = new PassengerBogie("Sleeper", 72);
        assertEquals("Sleeper", b.name);
        assertEquals(72, b.capacity);
    }

    @Test
    void testZeroCapacityThrowsException() {
        assertThrows(InvalidCapacityException.class,
                () -> new PassengerBogie("Ghost Car", 0),
                "Capacity 0 should throw InvalidCapacityException"
        );
    }

    @Test
    void testNegativeCapacityThrowsException() {
        assertThrows(InvalidCapacityException.class,
                () -> new PassengerBogie("Broken Car", -5),
                "Negative capacity should throw InvalidCapacityException"
        );
    }

    @Test
    void testExceptionMessageContainsCapacityValue() {
        InvalidCapacityException ex = assertThrows(
                InvalidCapacityException.class,
                () -> new PassengerBogie("Bad Car", -10)
        );
        assertTrue(ex.getMessage().contains("-10"), "Exception message should contain the invalid value");
    }

    @Test
    void testMinimumValidCapacityIsOne() throws InvalidCapacityException {
        PassengerBogie b = new PassengerBogie("Mini Car", 1);
        assertEquals(1, b.capacity, "Capacity of 1 should be valid");
    }

    @Test
    void testExceptionMessageContainsBogieNameContext() {
        InvalidCapacityException ex = assertThrows(
                InvalidCapacityException.class,
                () -> new PassengerBogie("SpecialBogie", 0)
        );
        assertTrue(ex.getMessage().contains("SpecialBogie"), "Exception should mention the bogie name");
    }
}
