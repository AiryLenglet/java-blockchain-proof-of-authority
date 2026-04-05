package ch.lenglet;

import ch.lenglet.core.BlockHeader;
import ch.lenglet.core.SignedBlock;
import ch.lenglet.core.VerifiedBlock;
import ch.lenglet.core.type.ValidatorId;
import ch.lenglet.gateway.AuditLogBlockChain;
import ch.lenglet.misc.Keys;
import ch.lenglet.misc.Signatures;

import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.time.Clock;
import java.util.Base64;

public class Main {

    public static void main(String[] args) throws Exception {

        final var privateKey = Keys.getPrivateKey(Path.of(System.getenv("PRIVATE_KEY")));
        final var publicKey = Keys.getX509PublicKey(Path.of(System.getenv("PUBLIC_KEY")));
        final var clock = Clock.systemDefaultZone();
        final var validatorId = ValidatorId.from("validator-1");

        final var blockchain = new AuditLogBlockChain() {
            @Override
            public void proposeBlock(SignedBlock block) {
                System.out.println(block);
            }

            @Override
            public VerifiedBlock getLastBlock() {
                final var genesisBlock = BlockHeader.createGenesisBlock(clock, privateKey, validatorId);

                try {
                    final var signatureToVerify = Signatures.createSHA256withRSASignature();
                    signatureToVerify.initVerify(publicKey);
                    signatureToVerify.update(genesisBlock.hash().getUTF_8Bytes());
                    if (!signatureToVerify.verify(Base64.getDecoder().decode(genesisBlock.validatorSignature()))) {
                        throw new IllegalStateException("Signature not matching block");
                    }
                    ;
                } catch (GeneralSecurityException e) {
                    throw new RuntimeException(e);
                }

                return new VerifiedBlock(genesisBlock.hash());
            }
        };

        final var produceBlockService = new ProduceBlockService(
                blockchain,
                clock,
                privateKey,
                validatorId
        );

        produceBlockService.execute();
    }
}
