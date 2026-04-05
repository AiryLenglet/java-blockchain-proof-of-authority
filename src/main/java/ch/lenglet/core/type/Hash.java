package ch.lenglet.core.type;

import ch.lenglet.misc.Bytes;

import static ch.lenglet.misc.Validation.requireNotBlank;

public class Hash {

    private final String value;

    private Hash(String value) {
        this.value = requireNotBlank(value);
    }

    public static Hash from(String value) {
        return new Hash(value);
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return "Hash[" + this.value + "]";
    }

    public byte[] getUTF_8Bytes() {
        return Bytes.getUTF_8_Bytes(this.value);
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Hash hash && hash.value.equals(this.value);
    }
}
