package utils;

public class Validator {
    public static boolean isPositiveDouble(String value) {
        return value.matches("^[+]?(\\d*\\.?\\d+)$");
    }

    public static boolean isPositiveInt(String value) {
        return value.matches("^[1-9]\\d*$");
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isDate(String value) {
        return value.matches("^\\d{4}-\\d{2}-\\d{2}$"); // yyyy-MM-dd
    }
}
