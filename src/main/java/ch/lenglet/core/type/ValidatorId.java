package ch.lenglet.core.type;

import static ch.lenglet.misc.Validation.requireNotBlank;

public class ValidatorId {

    private final String value;

    private ValidatorId(String value) {
        this.value = requireNotBlank(value);
    }

    public static ValidatorId from(String value) {
        return new ValidatorId(value);
    }

    @Override
    public String toString() {
        return "ValidatorId[" + this.value + "]";
    }

    public String getValue() {
        return this.value;
    }
}
