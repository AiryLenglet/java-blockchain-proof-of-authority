package ch.lenglet.core;

import ch.lenglet.core.type.Hash;
import ch.lenglet.misc.MessageDigests;

public class Sha256MessageDigest implements MessageDigest {
    @Override
    public Hash hash(String value) {
        return Hash.from(MessageDigests.sha256(value));
    }
}
