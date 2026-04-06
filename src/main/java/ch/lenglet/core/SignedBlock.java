package ch.lenglet.core;

import ch.lenglet.core.type.Base64Signature;
import ch.lenglet.core.type.Hash;
import ch.lenglet.core.type.ValidatorId;

public record SignedBlock(
        long timestamp,
        Hash previousHash,
        Hash dataHash,
        String data,
        Hash hash,
        ValidatorId validatorId,
        Base64Signature validatorSignature
) {
}
