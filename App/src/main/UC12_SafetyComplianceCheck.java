package main;

import java.util.ArrayList;
import java.util.List;

// UC12 - Safety Compliance Check for Goods Bogies (allMatch)
public class UC12_SafetyComplianceCheck {

    static class GoodsBogie {
        String type;   // "Cylindrical" or "Rectangular"
        String cargo;  // "Petroleum", "Grains", etc.

        GoodsBogie(String type, String cargo) {
            this.type  = type;
            this.cargo = cargo;
        }

        @Override
        public String toString() {
            return type + " carrying " + cargo;
        }
    }

    // Reusable method: check safety rule - Cylindrical bogies may only carry Petroleum
    public static boolean isSafeConsist(List<GoodsBogie> bogies) {
        return bogies.stream()
                .allMatch(b -> !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"));
    }

    public static void main(String[] args) {
        System.out.println("=== UC12: Safety Compliance Check (allMatch) ===");

        List<GoodsBogie> bogies = new ArrayList<>();
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Rectangular", "Grains"));
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));

        bogies.forEach(b -> System.out.println("  " + b));
        System.out.println("Safe? " + (isSafeConsist(bogies) ? "TRAIN IS SAFE ✓" : "UNSAFE CARGO ✗"));

        System.out.println("\n-- Adding unsafe bogie: Cylindrical carrying Grains --");
        bogies.add(new GoodsBogie("Cylindrical", "Grains"));
        System.out.println("Safe? " + (isSafeConsist(bogies) ? "TRAIN IS SAFE ✓" : "UNSAFE CARGO DETECTED ✗"));
    }
}

