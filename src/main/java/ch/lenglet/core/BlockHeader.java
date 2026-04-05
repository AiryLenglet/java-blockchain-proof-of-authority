package ch.lenglet.core;

import ch.lenglet.core.type.Hash;
import ch.lenglet.core.type.ValidatorId;
import ch.lenglet.misc.MessageDigests;

import java.security.PrivateKey;
import java.time.Clock;

import static ch.lenglet.misc.Json.normalize;

public class BlockHeader {

    public static SignedBlock createGenesisBlock(Clock clock, PrivateKey privateKey, ValidatorId validatorId) {
        final var data = """
                {
                }
                """;
        return new BlockHeader(
                clock.millis(),
                Hash.from("0000000000000000000000000000000000000000000000000000000000000000"),
                validatorId)
                .forge(data)
                .sign(privateKey);
    }

    private BlockHeader(long timestamp, Hash previousHash, ValidatorId validatorId) {
        this.timestamp = timestamp;
        this.previousHash = previousHash;
        this.validatorId = validatorId;
    }

    public static BlockHeader create(Clock clock, VerifiedBlock previousBlock, ValidatorId validatorId) {
        return new BlockHeader(
                clock.millis(),
                previousBlock.hash(),
                validatorId
        );
    }

    private final long timestamp;
    private final Hash previousHash;
    private final ValidatorId validatorId;

    public UnsignedBlock forge(String data) {

        return new UnsignedBlock(
                this.timestamp,
                this.validatorId,
                this.previousHash,
                Hash.from(MessageDigests.sha256(normalize(data))),
                data
        );
    }
}
