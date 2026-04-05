package ch.lenglet.misc;

public class Validation {

    public static String requireNotBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException();
        }
        return value;
    }

    public static <T> T requireNotNull(T value) {
        if (value == null) {
            throw new IllegalArgumentException();
        }
        return value;
    }
}
