package ch.lenglet.gateway;

import ch.lenglet.core.SignedBlock;
import ch.lenglet.core.UnverifiedBlock;
import ch.lenglet.core.VerifiedBlock;
import ch.lenglet.core.type.Base64Signature;
import ch.lenglet.core.type.Hash;
import ch.lenglet.core.type.ValidatorId;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Sorts;
import org.bson.Document;

import java.security.PublicKey;

public class MongoDbAuditLogBlockChain implements AuditLogBlockChain {

    private final MongoDatabase mongoDatabase;
    private final PublicKey publicKey;

    public MongoDbAuditLogBlockChain(
            MongoDatabase mongoDatabase,
            PublicKey publicKey
    ) {
        this.mongoDatabase = mongoDatabase;
        this.publicKey = publicKey;
    }

    @Override
    public void proposeBlock(SignedBlock block) {
        final var document = new Document()
                .append("timestamp", block.timestamp())
                .append("previousHash", block.previousHash().getValue())
                .append("dataHash", block.dataHash().getValue())
                .append("data", Document.parse(block.data()))
                .append("hash", block.hash().getValue())
                .append("validatorId", block.validatorId().getValue())
                .append("validatorSignature", block.validatorSignature().getValue());

        this.mongoDatabase.getCollection("auditLogBlocks")
                .insertOne(document);
    }

    @Override
    public VerifiedBlock getLastBlock() {
        final var collection = this.mongoDatabase.getCollection("auditLogBlocks");
        final var lastBlock = collection.find()
                .sort(Sorts.descending("_id"))
                .limit(1)
                .first();
        if (lastBlock == null) {
            throw new RuntimeException("Blockchain is empty");
        }
        return UnverifiedBlock.from(
                lastBlock.getLong("timestamp"),
                Hash.from(lastBlock.getString("previousHash")),
                ValidatorId.from(lastBlock.getString("validatorId")),
                Base64Signature.from(lastBlock.getString("validatorSignature")),
                Hash.from(lastBlock.getString("dataHash")),
                Hash.from(lastBlock.getString("hash")),
                lastBlock.get("data", Document.class).toJson()
        ).verify(this.publicKey);
    }
}
