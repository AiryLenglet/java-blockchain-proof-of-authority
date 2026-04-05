package ch.lenglet;

import ch.lenglet.core.BlockHeader;
import ch.lenglet.core.type.ValidatorId;
import ch.lenglet.gateway.AuditLogBlockChain;

import java.security.PrivateKey;
import java.time.Clock;

public class ProduceBlockService {

    private final AuditLogBlockChain auditLogBlockChain;
    private final Clock clock;
    private final PrivateKey privateKey;
    private final ValidatorId validatorId;

    public ProduceBlockService(
            AuditLogBlockChain auditLogBlockChain,
            Clock clock,
            PrivateKey privateKey,
            ValidatorId validatorId
    ) {
        this.auditLogBlockChain = auditLogBlockChain;
        this.clock = clock;
        this.privateKey = privateKey;
        this.validatorId = validatorId;
    }

    void execute() {
        final var lastBlock = auditLogBlockChain.getLastBlock();
        final var signedBlock = BlockHeader.create(this.clock, lastBlock, this.validatorId)
                .forge("""
                        {
                            "auditMessage": "something happened",
                            "dateTime": "2007-12-03T10:15:30.00Z"
                        }
                        """)
                .sign(this.privateKey);
        this.auditLogBlockChain.proposeBlock(signedBlock);
    }
}
