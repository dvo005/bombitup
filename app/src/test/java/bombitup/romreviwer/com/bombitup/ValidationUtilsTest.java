package bombitup.romreviwer.com.bombitup;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ValidationUtilsTest {

    @Test
    public void isInputValid_validInput_returnsTrue() {
        assertTrue("Both inputs are valid, should return true", ValidationUtils.isInputValid("1234567890", "10"));
    }

    @Test
    public void isInputValid_emptyPhone_returnsFalse() {
        assertFalse("Phone is empty, should return false", ValidationUtils.isInputValid("", "10"));
    }

    @Test
    public void isInputValid_emptyCount_returnsFalse() {
        assertFalse("Count is empty, should return false", ValidationUtils.isInputValid("1234567890", ""));
    }

    @Test
    public void isInputValid_bothEmpty_returnsFalse() {
        assertFalse("Both inputs are empty, should return false", ValidationUtils.isInputValid("", ""));
    }

    @Test
    public void isInputValid_nullPhone_returnsFalse() {
        assertFalse("Phone is null, should return false", ValidationUtils.isInputValid(null, "10"));
    }

    @Test
    public void isInputValid_nullCount_returnsFalse() {
        assertFalse("Count is null, should return false", ValidationUtils.isInputValid("1234567890", null));
    }

    @Test
    public void isInputValid_bothNull_returnsFalse() {
        assertFalse("Both inputs are null, should return false", ValidationUtils.isInputValid(null, null));
    }
}