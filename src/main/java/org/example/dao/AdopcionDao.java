package org.example.dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.models.Adopcion;
import org.example.models.AdopcionEstado;
import org.example.models.Adoptante;
import org.example.models.Animal;
import org.example.utils.DatabaseConnection;
import org.example.utils.Logger;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//    String objectId;
//    int id;
//    int animalId;
//    int adoptanteId;
//    LocalDate fechaSolicitud;
//    LocalDate fechaResolucion;
//    AdopcionEstado estado; // PENDIENTE, APROBADA, RECHAZADA
//    String observaciones;
//    String seguimiento;

public class AdopcionDao extends Dao {
    private MongoCollection<Document> getCollection() {
        return DatabaseConnection.getInstance().getDatabase().getCollection("Adopciones");
    }

    public Adopcion asAdopcion(Document doc) throws Exception {
        try {
            LocalDate fechaResolucion = null;
            String fechaResolucionTexto = doc.getString("fechaResolucion");
            if (fechaResolucionTexto != null) {
                fechaResolucion = LocalDate.parse(fechaResolucionTexto);
            }

            Adopcion adopcion = new Adopcion(
                    doc.getInteger("animalId"),
                    doc.getInteger("adoptanteId"),
                    LocalDate.parse(doc.getString("fechaSolicitud")),
                    fechaResolucion,
                    AdopcionEstado.valueOf(doc.getString("estado")),
                    doc.getString("observaciones"),
                    doc.getString("seguimiento")
            );
            adopcion.setObjectId(doc.getObjectId("_id").toString());
            adopcion.setId(doc.getInteger("id"));
            return adopcion;
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public Document asDocument(Adopcion adopcion) throws Exception {
        try {
            String fechaResolucion = adopcion.getFechaResolucion() == null
                    ? null
                    : adopcion.getFechaResolucion().toString();

            Document doc = new Document()
                    .append("id", adopcion.getId())
                    .append("animalId", adopcion.getAnimalId())
                    .append("adoptanteId", adopcion.getAdoptanteId())
                    .append("fechaSolicitud", adopcion.getFechaSolicitud().toString())
                    .append("fechaResolucion", fechaResolucion)
                    .append("estado", adopcion.getEstado().toString())
                    .append("observaciones", adopcion.getObservaciones())
                    .append("seguimiento", adopcion.getSeguimiento());
            return doc;
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public List<Adopcion> findAll() {
        List<Adopcion> lista = new ArrayList<>();
        try {
            for (Document doc : getCollection().find()) {
                lista.add(asAdopcion(doc));
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return lista;
    }

    public Adopcion findById(int id) {
        Document doc = getCollection().find(new Document("id", id)).first();
        if (doc == null) {
            return null;
        }
        Adopcion adopcion = null;
        try {
            adopcion = asAdopcion(doc);
        } catch (Exception e) {
            Logger.error(e);
        }
        return adopcion;
    }

    public List<Adopcion> findByEstado(AdopcionEstado estado) {
        List<Adopcion> lista = new ArrayList<>();
        try {
            for (Document doc : getCollection().find(new Document("estado", estado.toString()))) {
                lista.add(asAdopcion(doc));
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return lista;
    }

    public List<Adopcion> findByAnimal(Animal animal) {
        List<Adopcion> lista = new ArrayList<>();
        try {
            for (Document doc : getCollection().find(new Document("animalId", animal.getId()))) {
                lista.add(asAdopcion(doc));
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return lista;
    }

    public List<Adopcion> findByAdoptante(Adoptante adoptante) {
        List<Adopcion> lista = new ArrayList<>();
        try {
            for (Document doc : getCollection().find(new Document("adoptanteId", adoptante.getId()))) {
                lista.add(asAdopcion(doc));
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return lista;
    }

    public void create(Adopcion adopcion) throws Exception {
        try {
            // Asignar un ID único antes de insertarlo.
            int id = adopcion.getId();
            if (id == 0) {
                id = getNextId(new Document("_id", "adopcion_id"));
                adopcion.setId(id);
            }

            Document doc = asDocument(adopcion);
            getCollection().insertOne(doc);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    public void update(Adopcion adopcion) throws Exception {
        try {
            Document doc = asDocument(adopcion);
            getCollection().replaceOne(new Document("id", adopcion.getId()), doc);
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public void delete(int adopcionId) throws Exception {
        try {
            getCollection().deleteOne(new Document("id", adopcionId));
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }
}
