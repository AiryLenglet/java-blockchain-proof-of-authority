package ch.lenglet.core;

import ch.lenglet.core.type.Hash;
import ch.lenglet.core.type.Base64Signature;
import ch.lenglet.core.type.ValidatorId;
import ch.lenglet.misc.MessageDigests;
import ch.lenglet.misc.Signatures;

import java.security.GeneralSecurityException;
import java.security.PublicKey;

import static ch.lenglet.misc.Json.normalize;
import static ch.lenglet.misc.Validation.requireNotBlank;
import static ch.lenglet.misc.Validation.requireNotNull;

public class UnverifiedBlock {

    private final long timestamp;
    private final Hash previousHash;
    private final ValidatorId validatorId;
    private final Base64Signature validatorSignature;
    private final Hash dataHash;
    private final Hash hash;
    private final String data;

    private UnverifiedBlock(
            long timestamp,
            Hash previousHash,
            ValidatorId validatorId,
            Base64Signature validatorSignature,
            Hash dataHash,
            Hash hash,
            String data
    ) {
        this.timestamp = timestamp;
        this.previousHash = requireNotNull(previousHash);
        this.validatorId = requireNotNull(validatorId);
        this.validatorSignature = requireNotNull(validatorSignature);
        this.dataHash = requireNotNull(dataHash);
        this.hash = requireNotNull(hash);
        this.data = requireNotBlank(data);
    }

    public static UnverifiedBlock from(
            long timestamp,
            Hash previousHash,
            ValidatorId validatorId,
            Base64Signature validatorSignature,
            Hash dataHash,
            Hash hash,
            String data
    ) {
        return new UnverifiedBlock(
                timestamp,
                previousHash,
                validatorId,
                validatorSignature,
                dataHash,
                hash,
                data
        );
    }

    public VerifiedBlock verify(PublicKey publicKey) {
        final var dataHash = Hash.from(MessageDigests.sha256(normalize(data)));
        if(!dataHash.equals(this.dataHash)) {
            throw new RuntimeException("Data hash is not matching");
        }
        final var hash = Hash.from(MessageDigests.sha256(this.timestamp + this.previousHash.getValue() + validatorId.getValue() + this.dataHash.getValue()));
        if (!hash.equals(this.hash)) {
            throw new RuntimeException("Hash not matching");
        }

        try {
            final var signatureToVerify = Signatures.createSHA256withRSASignature();
            signatureToVerify.initVerify(publicKey);
            signatureToVerify.update(hash.getUTF_8Bytes());
            if (!signatureToVerify.verify(this.validatorSignature.getBytes())) {
                throw new IllegalStateException("Signature not matching block");
            }
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Exception occurred verifying block", e);
        }
        return new VerifiedBlock(hash);
    }
}
