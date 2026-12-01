package org.example.dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.utils.DatabaseConnection;

abstract public class Dao {
    protected MongoCollection<Document> getCounters() {
        // Tabla para poder autoincrementar los ID de las nuevas inserciones.
        return DatabaseConnection.getInstance().getDatabase().getCollection("Counters");
    }

    protected int getNextId(Document filter) {
        // Usar la colección de contadores
        MongoCollection<Document> counters = getCounters();

        // Obtener el siguiente valor del contador
        Document counterDoc = counters.find(filter).first();

        int id = 0;
        if (counterDoc == null) {
            // Crear el contador si no existe
            counters.insertOne(filter.append("seq", 1));
            id = 1;
        } else {
            // Incrementar el valor del contador
            id = counterDoc.getInteger("seq") + 1;
            counters.updateOne(filter, new Document("$set", new Document("seq", id)));
        }

        return id;
    }
}
