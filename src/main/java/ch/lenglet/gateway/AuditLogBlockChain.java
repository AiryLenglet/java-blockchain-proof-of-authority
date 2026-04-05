package ch.lenglet.gateway;

import ch.lenglet.core.SignedBlock;
import ch.lenglet.core.VerifiedBlock;

public interface AuditLogBlockChain {

    void proposeBlock(SignedBlock block);

    VerifiedBlock getLastBlock();
}
