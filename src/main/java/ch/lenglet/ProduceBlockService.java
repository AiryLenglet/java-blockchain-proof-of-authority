package ch.lenglet;

import ch.lenglet.core.BlockFactory;
import ch.lenglet.gateway.AuditLogBlockChain;

import java.security.PrivateKey;

public class ProduceBlockService {

    private final AuditLogBlockChain auditLogBlockChain;
    private final BlockFactory blockFactory;
    private final PrivateKey privateKey;

    public ProduceBlockService(
            AuditLogBlockChain auditLogBlockChain,
            BlockFactory blockFactory,
            PrivateKey privateKey
    ) {
        this.auditLogBlockChain = auditLogBlockChain;
        this.blockFactory = blockFactory;
        this.privateKey = privateKey;
    }

    void execute() {
        final var lastBlock = auditLogBlockChain.getLastBlock();
        final var signedBlock = this.blockFactory.createHeader(lastBlock)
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
