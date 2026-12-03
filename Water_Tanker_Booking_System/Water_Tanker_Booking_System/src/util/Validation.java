package util;

public class Validation {

    // Simple mobile validation: exactly 10 numeric digits.
    public static boolean isValidMobile(String mobile) {
        return mobile != null && mobile.matches("[0-9]{10}");
    }

    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
