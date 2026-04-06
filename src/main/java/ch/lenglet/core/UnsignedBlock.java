package ch.lenglet.core;

import ch.lenglet.core.type.Base64Signature;
import ch.lenglet.core.type.Hash;
import ch.lenglet.core.type.ValidatorId;
import ch.lenglet.misc.MessageDigests;

import java.security.PrivateKey;

public record UnsignedBlock(
        long timestamp,
        ValidatorId validatorId,
        Hash previousHash,
        Hash dataHash,
        String data
) {
    public SignedBlock sign(PrivateKey privateKey) {
        final var hash = this.calculateHash();
        final var signature = Base64Signature.from(hash, privateKey);
        return new SignedBlock(
                this.timestamp,
                this.previousHash,
                this.dataHash,
                this.data,
                hash,
                this.validatorId,
                signature
        );
    }

    private Hash calculateHash() {
        return Hash.from(MessageDigests.sha256(this.timestamp + this.previousHash.getValue() + validatorId.getValue() + this.dataHash.getValue()));
    }
}
