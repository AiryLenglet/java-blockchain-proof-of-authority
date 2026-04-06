package ch.lenglet.core;

import ch.lenglet.core.type.Hash;
import ch.lenglet.core.type.ValidatorId;

import java.security.PrivateKey;
import java.time.Clock;

import static ch.lenglet.misc.Json.normalize;

public class BlockHeader {

    public static SignedBlock createGenesisBlock(Clock clock, PrivateKey privateKey, ValidatorId validatorId, MessageDigest messageDigest) {
        final var data = """
                {
                }
                """;
        return new BlockHeader(
                clock.millis(),
                Hash.from("0000000000000000000000000000000000000000000000000000000000000000"),
                validatorId,
                messageDigest)
                .forge(data)
                .sign(privateKey);
    }

    private BlockHeader(
            long timestamp,
            Hash previousHash,
            ValidatorId validatorId,
            MessageDigest messageDigest
    ) {
        this.timestamp = timestamp;
        this.previousHash = previousHash;
        this.validatorId = validatorId;
        this.messageDigest = messageDigest;
    }

    public static BlockHeader create(Clock clock, VerifiedBlock previousBlock, ValidatorId validatorId, MessageDigest messageDigest) {
        return new BlockHeader(
                clock.millis(),
                previousBlock.hash(),
                validatorId,
                messageDigest
        );
    }

    private final long timestamp;
    private final Hash previousHash;
    private final ValidatorId validatorId;

    private final MessageDigest messageDigest;

    public UnsignedBlock forge(String data) {

        return new UnsignedBlock(
                this.timestamp,
                this.validatorId,
                this.previousHash,
                this.messageDigest.hash(normalize(data)),
                data,
                this.messageDigest
        );
    }
}
