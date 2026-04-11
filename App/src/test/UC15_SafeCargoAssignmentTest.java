package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// UC15 - Test: Safe Cargo Assignment Using try-catch-finally
public class UC15_SafeCargoAssignmentTest {

    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) { super(message); }
    }

    static class GoodsBogie {
        String shape;
        String cargo;

        GoodsBogie(String shape) { this.shape = shape; }

        void assignCargo(String cargoType) {
            if (shape.equals("Rectangular") && cargoType.equals("Petroleum")) {
                throw new CargoSafetyException(
                        "UNSAFE: Petroleum cannot be loaded into a Rectangular bogie!"
                );
            }
            this.cargo = cargoType;
        }
    }

    @Test
    void testCylindricalPetroleumAssignmentSucceeds() {
        GoodsBogie b = new GoodsBogie("Cylindrical");
        assertDoesNotThrow(() -> b.assignCargo("Petroleum"),
                "Cylindrical+Petroleum should be a safe assignment");
        assertEquals("Petroleum", b.cargo);
    }

    @Test
    void testRectangularPetroleumThrowsException() {
        GoodsBogie b = new GoodsBogie("Rectangular");
        assertThrows(CargoSafetyException.class,
                () -> b.assignCargo("Petroleum"),
                "Rectangular+Petroleum should throw CargoSafetyException"
        );
    }

    @Test
    void testRectangularGrainsIsAllowed() {
        GoodsBogie b = new GoodsBogie("Rectangular");
        assertDoesNotThrow(() -> b.assignCargo("Grains"),
                "Rectangular+Grains should be safe");
        assertEquals("Grains", b.cargo);
    }

    @Test
    void testExceptionMessageDescribesViolation() {
        GoodsBogie b = new GoodsBogie("Rectangular");
        CargoSafetyException ex = assertThrows(
                CargoSafetyException.class,
                () -> b.assignCargo("Petroleum")
        );
        assertTrue(ex.getMessage().contains("Petroleum"), "Message should mention Petroleum");
        assertTrue(ex.getMessage().contains("Rectangular"), "Message should mention Rectangular");
    }

    @Test
    void testCargoFieldIsNullAfterFailedAssignment() {
        GoodsBogie b = new GoodsBogie("Rectangular");
        try {
            b.assignCargo("Petroleum");
        } catch (CargoSafetyException ignored) {}
        assertNull(b.cargo, "Cargo should remain null after a failed assignment");
    }

    @Test
    void testMultipleValidAssignmentsWork() {
        GoodsBogie b = new GoodsBogie("Rectangular");
        assertDoesNotThrow(() -> b.assignCargo("Coal"));
        assertDoesNotThrow(() -> b.assignCargo("Grains"));
        assertEquals("Grains", b.cargo, "Last successful cargo should be stored");
    }
}
