db.createCollection("auditLogBlocks");
db.auditLogBlocks.createIndex(
           {
                "previousHash": 1
           },
           {
                unique: true
           }
);