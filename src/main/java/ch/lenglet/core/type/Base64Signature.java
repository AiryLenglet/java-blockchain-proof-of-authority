package ch.lenglet.core.type;

import java.util.Base64;

import static ch.lenglet.misc.Validation.requireNotBlank;

public class Base64Signature {

    private final String value;

    private Base64Signature(String value) {
        this.value = requireNotBlank(value);
    }

    public static Base64Signature from(String value) {
        return new Base64Signature(value);
    }

    public static Base64Signature from(byte[] value) {
        return new Base64Signature(Base64.getEncoder().encodeToString(value));
    }

    public String getValue() {
        return this.value;
    }

    public byte[] getBytes() {
        return Base64.getDecoder().decode(this.value);
    }

    @Override
    public String toString() {
        return "Base64Signature[" + this.value + "]";
    }
}
