package org.example.dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.models.Refugio;
import org.example.utils.DatabaseConnection;
import org.example.utils.Logger;

import java.time.LocalDate;

//     String objectId;
//    String nombre;
//    LocalDate fechaApertura;
//    String informacionContacto;
//    String cif;
//    String razonSocial;
//    String direccion;

public class RefugioDao {
    private MongoCollection<Document> getCollection() {
        return DatabaseConnection.getInstance().getDatabase().getCollection("Refugio");
    }

    public Refugio asRefugio(Document doc) throws Exception {
        try {
            Refugio refugio = new Refugio(
                    doc.getString("nombre"),
                    LocalDate.parse(doc.getString("fechaApertura")),
                    doc.getString("informacionContacto"),
                    doc.getString("cif"),
                    doc.getString("razonSocial"),
                    doc.getString("direccion")
            );
            refugio.setObjectId(doc.getObjectId("_id").toString());
            return refugio;
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    private Document asDocument(Refugio refugio) throws Exception {
        try {
            Document doc = new Document()
                    .append("nombre", refugio.getNombre())
                    .append("fechaApertura", refugio.getFechaApertura().toString())
                    .append("informacionContacto", refugio.getInformacionContacto())
                    .append("cif", refugio.getCif())
                    .append("razonSocial", refugio.getRazonSocial())
                    .append("direccion", refugio.getDireccion());

            return doc;
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }

    public Refugio leerDatosRefugio() {
        Document doc = getCollection().find().first();
        if (doc == null) {
            return null;
        }
        Refugio refugio = null;
        try {
            refugio = asRefugio(doc);
        } catch (Exception e) {
            Logger.error(e);
        }
        return refugio;
    }

    public void modificarDatosRefugio(Refugio refugio) throws Exception {
        try {
            Document doc = asDocument(refugio);
            // No hacemos replaceOne, porque la primera vez no tenemos el _id, y después tampoco se necesita.
            //getCollection().replaceOne(new Document("_id", refugio.getObjectId()), doc);
            getCollection().deleteMany(new Document());
            getCollection().insertOne(doc);
        } catch (Exception e) {
            Logger.error(e);
            throw new Exception(e);
        }
    }
}
