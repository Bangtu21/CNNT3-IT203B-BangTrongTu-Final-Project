package utils;

public class ValidationUtil {
    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    public static boolean isValidType(String type) {
        return type.equalsIgnoreCase("NORMAL") || type.equalsIgnoreCase("VIP");
    }
}
