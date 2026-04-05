package ch.lenglet.misc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MessageDigests {
    public static MessageDigest createSHA256MessageDigest() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static String sha256(String input) {
        byte[] hash = createSHA256MessageDigest().digest(input.getBytes());
        return Bytes.formatHexadecimalString(hash);
    }
}
