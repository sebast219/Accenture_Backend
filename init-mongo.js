db = db.getSiblingDB('franchisedb');

db.createCollection('franchises');
db.createCollection('branches');
db.createCollection('products');

db.franchises.createIndex({ "name": 1 });
db.branches.createIndex({ "franchiseId": 1 });
db.branches.createIndex({ "name": 1 });

db.products.createIndex({ "branchId": 1, "stock": -1 });
db.products.createIndex({ "stock": -1 });

if (db.franchises.countDocuments() === 0) {
    var franchiseId = db.franchises.insertOne({
        name: "McDonald's Test"
    }).insertedId;

    var branchId = db.branches.insertOne({
        name: "Sucursal Centro",
        franchiseId: franchiseId
    }).insertedId;

    db.products.insertMany([
        {
            name: "Big Mac",
            stock: 100,
            branchId: branchId
        },
        {
            name: "Quarter Pounder",
            stock: 75,
            branchId: branchId
        },
        {
            name: "McNuggets",
            stock: 150,
            branchId: branchId
        }
    ]);
}

print('✅ Database initialized successfully');
print('📊 Collections: franchises, branches, products');
print('🔍 Indexes created for optimal performance');
print('📝 Sample data inserted');
