package main;

// UC15 - Safe Cargo Assignment Using try-catch-finally
public class UC15_SafeCargoAssignment {

    // Custom unchecked (runtime) exception for unsafe cargo
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    static class GoodsBogie {
        String shape;
        String cargo;

        GoodsBogie(String shape) {
            this.shape = shape;
        }

        // Validates and assigns cargo; throws CargoSafetyException on violation
        void assignCargo(String cargoType) {
            if (shape.equals("Rectangular") && cargoType.equals("Petroleum")) {
                throw new CargoSafetyException(
                        "UNSAFE: Petroleum cannot be loaded into a Rectangular bogie!"
                );
            }
            this.cargo = cargoType;
            System.out.println("Cargo '" + cargoType + "' assigned to " + shape + " bogie.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== UC15: Safe Cargo Assignment (try-catch-finally) ===");

        // Safe assignment
        System.out.println("\n-- Safe: Cylindrical + Petroleum --");
        GoodsBogie cyl = new GoodsBogie("Cylindrical");
        try {
            cyl.assignCargo("Petroleum");
        } catch (CargoSafetyException e) {
            System.out.println("Safety Error: " + e.getMessage());
        } finally {
            System.out.println("[finally] Cargo assignment operation complete.");
        }

        // Unsafe assignment
        System.out.println("\n-- Unsafe: Rectangular + Petroleum --");
        GoodsBogie rect = new GoodsBogie("Rectangular");
        try {
            rect.assignCargo("Petroleum");
        } catch (CargoSafetyException e) {
            System.out.println("Safety Error: " + e.getMessage());
        } finally {
            System.out.println("[finally] Cargo assignment operation complete.");
        }

        System.out.println("\nApplication continues safely.");
    }
}

