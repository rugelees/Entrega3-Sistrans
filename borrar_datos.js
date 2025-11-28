// Script para borrar todos los datos de la base de datos 'sistrans'
db = db.getSiblingDB('sistrans');
db.getCollectionNames().forEach(function (collection_name) {
    print("Borrando colección: " + collection_name);
    db.getCollection(collection_name).drop();
});
print("Todos los datos de 'sistrans' han sido borrados.");