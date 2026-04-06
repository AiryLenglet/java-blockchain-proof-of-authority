package ch.lenglet.core;

import ch.lenglet.core.type.Hash;

public interface MessageDigest {

    Hash hash(String value);
}
