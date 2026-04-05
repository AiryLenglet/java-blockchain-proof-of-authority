package ch.lenglet;

import ch.lenglet.core.BlockHeader;
import ch.lenglet.core.SignedBlock;
import ch.lenglet.core.VerifiedBlock;
import ch.lenglet.core.type.ValidatorId;
import ch.lenglet.gateway.AuditLogBlockChain;
import ch.lenglet.gateway.MongoDbAuditLogBlockChain;
import ch.lenglet.misc.Keys;
import ch.lenglet.misc.Signatures;
import com.mongodb.client.MongoClients;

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
        final var mongoClient = MongoClients.create("mongodb://root:pass@localhost:27017/?retryWrites=false&replicaSet=rs0");
        final var mongoDatabase = mongoClient.getDatabase("local");

        final var blockchain = new MongoDbAuditLogBlockChain(mongoDatabase);

        final var produceBlockService = new ProduceBlockService(
                blockchain,
                clock,
                privateKey,
                validatorId
        );

        produceBlockService.execute();
    }
}
