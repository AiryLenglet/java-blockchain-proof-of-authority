package ch.lenglet.core;

import ch.lenglet.core.type.ValidatorId;

import java.time.Clock;

public class BlockFactory {

    private final MessageDigest messageDigest;
    private final Clock clock;
    private final ValidatorId validatorId;

    public BlockFactory(
            MessageDigest messageDigest,
            Clock clock,
            ValidatorId validatorId
    ) {
        this.messageDigest = messageDigest;
        this.clock = clock;
        this.validatorId = validatorId;
    }

    public BlockHeader createHeader(VerifiedBlock previousBlock) {
        return BlockHeader.create(
                this.clock,
                previousBlock,
                this.validatorId,
                this.messageDigest
        );
    }
}
