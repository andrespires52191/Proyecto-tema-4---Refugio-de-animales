package org.example.dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.models.Adoptante;
import org.example.utils.DatabaseConnection;
import org.example.utils.Logger;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//    String objectId;
//    int id;
//    String dni;
//    String nombre;
//    String apellidos;
//    String telefono;
//    String direccion;
//    String email;
//    LocalDate fechaRegistro;
//    String preferenciasAdopcion;

public class AdoptanteDao extends Dao {
    private MongoCollection<Document> getCollection() {
        return DatabaseConnection.getInstance().getDatabase().getCollection("Adoptantes");
    }

    public Adoptante asAdoptante(Document doc) throws Exception {
        try {
            Adoptante adoptante = new Adoptante(
                    doc.getString("dni"),
                    doc.getString("nombre"),
                    doc.getString("apellidos"),
                    doc.getString("telefono"),
                    doc.getString("direccion"),
                    doc.getString("email"),
                    LocalDate.parse(doc.getString("fechaRegistro")),
                    doc.getString("preferenciasAdopcion")
            );
            adoptante.setObjectId(doc.getObjectId("_id").toString());
            adoptante.setId(doc.getInteger("id"));
            return adoptante;
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public Document asDocument(Adoptante adoptante) throws Exception {
        try {
            Document doc = new Document()
                    .append("id", adoptante.getId())
                    .append("dni", adoptante.getDni())
                    .append("nombre", adoptante.getNombre())
                    .append("apellidos", adoptante.getApellidos())
                    .append("telefono", adoptante.getTelefono())
                    .append("direccion", adoptante.getDireccion())
                    .append("email", adoptante.getEmail())
                    .append("fechaRegistro", adoptante.getFechaRegistro().toString())
                    .append("preferenciasAdopcion", adoptante.getPreferenciasAdopcion());
            return doc;
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public List<Adoptante> findAll() {
        List<Adoptante> lista = new ArrayList<>();
        try {
            for (Document doc : getCollection().find()) {
                lista.add(asAdoptante(doc));
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return lista;
    }

    public Adoptante findById(int id) {
        Document doc = getCollection().find(new Document("id", id)).first();
        if (doc == null) {
            return null;
        }
        Adoptante adoptante = null;
        try {
            adoptante = asAdoptante(doc);
        } catch (Exception e) {
            Logger.error(e);
        }
        return adoptante;
    }

    public Adoptante findByDNI(String dni) {
        Adoptante adoptante = null;
        try {
            Document doc = getCollection().find(new Document("dni", dni)).first();
            if (doc != null) {
                adoptante = asAdoptante(doc);
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return adoptante;
    }

    public List<Adoptante> findByNombre(String nombre) {
        List<Adoptante> lista = new ArrayList<>();
        try {
            for (Document doc : getCollection().find(new Document("nombre", nombre))) {
                lista.add(asAdoptante(doc));
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return lista;
    }

    public List<Adoptante> findByApellidos(String apellidos) {
        List<Adoptante> lista = new ArrayList<>();
        try {
            for (Document doc : getCollection().find(new Document("apellidos", apellidos))) {
                lista.add(asAdoptante(doc));
            }
        } catch (Exception e) {
            Logger.error(e);
        }
        return lista;
    }

    public void create(Adoptante adoptante) throws Exception {
        try {
            // Asignar un ID único antes de insertarlo.
            int id = adoptante.getId();
            if (id == 0) {
                id = getNextId(new Document("_id", "adoptante_id"));
                adoptante.setId(id);
            }

            Document doc = asDocument(adoptante);
            getCollection().insertOne(doc);
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public void update(Adoptante adoptante) throws Exception {
        try {
            Document doc = asDocument(adoptante);
            getCollection().replaceOne(new Document("id", adoptante.getId()), doc);
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public void delete(int adoptanteId) throws Exception {
        try {
            getCollection().deleteOne(new Document("id", adoptanteId));
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }
}
