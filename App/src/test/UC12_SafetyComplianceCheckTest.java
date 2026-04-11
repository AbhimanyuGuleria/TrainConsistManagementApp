package test;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

// UC12 - Test: Safety Compliance Check
public class UC12_SafetyComplianceCheckTest {

    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type, String cargo) {
            this.type  = type;
            this.cargo = cargo;
        }
    }

    private boolean isSafeConsist(List<GoodsBogie> bogies) {
        return bogies.stream()
                .allMatch(b -> !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"));
    }

    @Test
    void testAllCylindricalWithPetroleumIsSafe() {
        List<GoodsBogie> bogies = new ArrayList<>();
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        assertTrue(isSafeConsist(bogies), "All Cylindrical+Petroleum should be safe");
    }

    @Test
    void testRectangularWithAnyCargoIsSafe() {
        List<GoodsBogie> bogies = new ArrayList<>();
        bogies.add(new GoodsBogie("Rectangular", "Grains"));
        bogies.add(new GoodsBogie("Rectangular", "Petroleum"));
        assertTrue(isSafeConsist(bogies), "Rectangular bogies accept any cargo");
    }

    @Test
    void testCylindricalWithGrainsIsUnsafe() {
        List<GoodsBogie> bogies = new ArrayList<>();
        bogies.add(new GoodsBogie("Cylindrical", "Grains"));
        assertFalse(isSafeConsist(bogies), "Cylindrical+Grains should be unsafe");
    }

    @Test
    void testMixedSafeConsist() {
        List<GoodsBogie> bogies = new ArrayList<>();
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Rectangular", "Grains"));
        assertTrue(isSafeConsist(bogies), "Mixed but compliant consist should be safe");
    }

    @Test
    void testOneCylindricalViolationMakesUnsafe() {
        List<GoodsBogie> bogies = new ArrayList<>();
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Cylindrical", "Grains")); // violation
        assertFalse(isSafeConsist(bogies), "One violation should make entire consist unsafe");
    }

    @Test
    void testEmptyConsistIsSafe() {
        List<GoodsBogie> empty = new ArrayList<>();
        assertTrue(isSafeConsist(empty), "Empty consist should pass allMatch (vacuous truth)");
    }
}
