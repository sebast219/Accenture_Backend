// 🎯 LECCIÓN 1: Inicialización de MongoDB
// Este script se ejecuta automáticamente cuando MongoDB inicia por primera vez

// Seleccionar la base de datos
db = db.getSiblingDB('franchisedb');

// 🎯 LECCIÓN 2: Crear colecciones
// MongoDB las crea automáticamente, pero es buena práctica hacerlo explícito
db.createCollection('franchises');
db.createCollection('branches');
db.createCollection('products');

// 🎯 LECCIÓN 3: Crear índices para mejor rendimiento
// Los índices son CLAVE para queries rápidas

// Índice para búsquedas por nombre de franquicia
db.franchises.createIndex({ "name": 1 });

// Índices para sucursales (búsquedas por franquicia y nombre)
db.branches.createIndex({ "franchiseId": 1 });
db.branches.createIndex({ "name": 1 });

// 🎯 LECCIÓN 4: Índice compuesto para productos
// Este índice acelera el endpoint top-products
db.products.createIndex({ "branchId": 1, "stock": -1 });

// Índice individual para stock (para ordenamientos)
db.products.createIndex({ "stock": -1 });

// 🎯 LECCIÓN 5: Insertar datos de ejemplo (opcional)
// Útil para desarrollo y testing
if (db.franchises.countDocuments() === 0) {
    // Insertar franquicia de ejemplo
    var franchiseId = db.franchises.insertOne({
        name: "McDonald's Test"
    }).insertedId;

    // Insertar sucursal de ejemplo
    var branchId = db.branches.insertOne({
        name: "Sucursal Centro",
        franchiseId: franchiseId
    }).insertedId;

    // Insertar productos de ejemplo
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
