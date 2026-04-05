package ch.lenglet.misc;

import java.nio.charset.StandardCharsets;

public class Bytes {
    public static byte[] getUTF_8_Bytes(String aString) {
        return aString.getBytes(StandardCharsets.UTF_8);
    }

    public static String formatHexadecimalString(byte[] hash) {
        final var result = new StringBuilder();
        for (final var b : hash) {
            final var hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                result.append('0');
            }
            result.append(hex);
        }
        return result.toString();
    }
}
