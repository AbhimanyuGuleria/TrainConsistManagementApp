package test;

import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.*;

// UC11 - Test: Validate Train ID & Cargo Codes
public class UC11_ValidateTrainIDCargoCodesTest {

    private static final Pattern TRAIN_ID_PATTERN   = Pattern.compile("TRN-\\d{4}");
    private static final Pattern CARGO_CODE_PATTERN = Pattern.compile("PET-[A-Z]{2}");

    private boolean isValidTrainID(String input)   { return TRAIN_ID_PATTERN.matcher(input).matches();   }
    private boolean isValidCargoCode(String input) { return CARGO_CODE_PATTERN.matcher(input).matches(); }

    // --- Train ID Tests ---
    @Test
    void testValidTrainID() {
        assertTrue(isValidTrainID("TRN-1234"), "TRN-1234 should be valid");
    }

    @Test
    void testValidTrainIDWithLeadingZeros() {
        assertTrue(isValidTrainID("TRN-0001"), "TRN-0001 should be valid");
    }

    @Test
    void testInvalidTrainIDTooFewDigits() {
        assertFalse(isValidTrainID("TRN-99"), "TRN-99 should be invalid (only 2 digits)");
    }

    @Test
    void testInvalidTrainIDWrongPrefix() {
        assertFalse(isValidTrainID("ABC-1234"), "ABC-1234 should be invalid prefix");
    }

    @Test
    void testInvalidTrainIDTooManyDigits() {
        assertFalse(isValidTrainID("TRN-12345"), "TRN-12345 should be invalid (5 digits)");
    }

    @Test
    void testInvalidTrainIDEmptyString() {
        assertFalse(isValidTrainID(""), "Empty string should be invalid Train ID");
    }

    // --- Cargo Code Tests ---
    @Test
    void testValidCargoCode() {
        assertTrue(isValidCargoCode("PET-AB"), "PET-AB should be valid");
    }

    @Test
    void testValidCargoCodeAllCaps() {
        assertTrue(isValidCargoCode("PET-XY"), "PET-XY should be valid");
    }

    @Test
    void testInvalidCargoCodeLowercase() {
        assertFalse(isValidCargoCode("PET-xy"), "Lowercase letters should be invalid");
    }

    @Test
    void testInvalidCargoCodeWrongPrefix() {
        assertFalse(isValidCargoCode("GOO-AB"), "GOO-AB should be invalid prefix");
    }

    @Test
    void testInvalidCargoCodeTooManyLetters() {
        assertFalse(isValidCargoCode("PET-ABC"), "PET-ABC should be invalid (3 letters)");
    }

    @Test
    void testInvalidCargoCodeEmptyString() {
        assertFalse(isValidCargoCode(""), "Empty string should be invalid Cargo Code");
    }
}
