package ch.lenglet.gateway;

import ch.lenglet.core.SignedBlock;
import ch.lenglet.core.VerifiedBlock;
import ch.lenglet.core.type.Hash;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Sorts;
import org.bson.Document;

public class MongoDbAuditLogBlockChain implements AuditLogBlockChain {

    private final MongoDatabase mongoDatabase;

    public MongoDbAuditLogBlockChain(
            MongoDatabase mongoDatabase
    ) {
        this.mongoDatabase = mongoDatabase;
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
                .append("validatorSignature", block.validatorSignature());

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
        return new VerifiedBlock(Hash.from(lastBlock.getString("hash")));
    }
}
