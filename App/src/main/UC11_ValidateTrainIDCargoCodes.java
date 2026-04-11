package main;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

// UC11 - Validate Train ID & Cargo Codes (Regular Expressions)
public class UC11_ValidateTrainIDCargoCodes {

    // Compiled patterns (reusable)
    private static final Pattern TRAIN_ID_PATTERN  = Pattern.compile("TRN-\\d{4}");
    private static final Pattern CARGO_CODE_PATTERN = Pattern.compile("PET-[A-Z]{2}");

    public static boolean isValidTrainID(String input) {
        Matcher m = TRAIN_ID_PATTERN.matcher(input);
        return m.matches();
    }

    public static boolean isValidCargoCode(String input) {
        Matcher m = CARGO_CODE_PATTERN.matcher(input);
        return m.matches();
    }

    public static void main(String[] args) {
        System.out.println("=== UC11: Validate Train ID & Cargo Codes (Regex) ===");

        String[] trainIDs   = { "TRN-1234", "TRN-99", "TRN-5678", "ABC-1234" };
        String[] cargoCodes = { "PET-AB",   "PET-xyz", "PET-XY",  "GOO-AB"  };

        System.out.println("\n-- Train ID Validation --");
        for (String id : trainIDs) {
            System.out.println(id + " --> " + (isValidTrainID(id) ? "VALID" : "INVALID"));
        }

        System.out.println("\n-- Cargo Code Validation --");
        for (String code : cargoCodes) {
            System.out.println(code + " --> " + (isValidCargoCode(code) ? "VALID" : "INVALID"));
        }
    }
}

