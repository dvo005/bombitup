package bombitup.romreviwer.com.bombitup;

public class ValidationUtils {

    /**
     * Validates the input for phone number and count.
     *
     * @param phone The phone number string.
     * @param count The count string.
     * @return true if both strings are not empty, false otherwise.
     */
    public static boolean isInputValid(String phone, String count) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        if (count == null || count.isEmpty()) {
            return false;
        }
        return true;
    }
}