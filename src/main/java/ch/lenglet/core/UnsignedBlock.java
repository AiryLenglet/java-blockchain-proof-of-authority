package ch.lenglet.core;

import ch.lenglet.core.type.Base64Signature;
import ch.lenglet.core.type.Hash;
import ch.lenglet.core.type.ValidatorId;
import ch.lenglet.misc.MessageDigests;

import java.security.GeneralSecurityException;
import java.security.PrivateKey;

import static ch.lenglet.misc.Signatures.createSHA256withRSASignature;

public record UnsignedBlock(
        long timestamp,
        ValidatorId validatorId,
        Hash previousHash,
        Hash dataHash,
        String data
) {
    public SignedBlock sign(PrivateKey privateKey) {
        try {
            final var hash = this.calculateHash();
            final var signature = createSHA256withRSASignature();
            signature.initSign(privateKey);
            signature.update(hash.getUTF_8Bytes());
            final var base64Signature = Base64Signature.from(signature.sign());
            return new SignedBlock(
                    this.timestamp,
                    this.previousHash,
                    this.dataHash,
                    this.data,
                    hash,
                    this.validatorId,
                    base64Signature
            );
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Exception occurred signing block", e);
        }
    }

    private Hash calculateHash() {
        return Hash.from(MessageDigests.sha256(this.timestamp + this.previousHash.getValue() + validatorId.getValue() + this.dataHash.getValue()));
    }
}
