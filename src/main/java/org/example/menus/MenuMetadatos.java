package org.example.menus;

import org.bson.Document;
import org.example.utils.DatabaseConnection;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import static org.example.utils.EntradaDatos.preguntar;

public class MenuMetadatos {
    public MenuMetadatos() {
        //La aplicación deberá permitir consultar y exportar los metadatos de la base de datos,
        //sus colecciones e índices.

        //Listado y exportación de los metadatos de las bases de datos:
        //BBDD (nombre, colecciones, índices...).
        //Colecciones de la BBDD (nombre de la colección, número de documentos, índices
        //asociados...).
        //Índices de las colecciones (nombre, campos sobre los que se aplican y tipo de índice).
        //La aplicación deberá permitir consultar y exportar los metadatos de la base de datos,
        //sus colecciones e índices.
        //Se deberán utilizar documentos anidados y arrays para almacenar información relacionada
        //cuando corresponda.
        //La aplicación deberá gestionar correctamente las referencias entre las diferentes
        //colecciones.

        final String MENU = "1. Visualizar metadatos\n" +
                "2. Exportar metadatos datos\n" +
                "3. Volver al menú principal";

        int accion = -1;
        while (accion != 3) {
            try {
                accion = Integer.parseInt(preguntar("Elija una opción:\n" + MENU + "\n\nAcción: "));
            } catch (NumberFormatException e) {
                accion = -1;
            }

            switch (accion) {
                case 1:
                    visualizarDatos();
                    break;
                case 2:
                    exportarDatos();
                    break;
                case 3:
                    // Volver al menú principal
                    break;
                default:
                    System.out.println("Acción no válida");
            }

            System.out.println();
        }

    }


    private String extraerMetadatos() {
        DatabaseConnection dbConnection = DatabaseConnection.getInstance();
        String metadatos = "";
        metadatos += "Metadatos de la base de datos:\n";
        metadatos += "Nombre de la BD: " + dbConnection.getDatabase().getName() + "\n";
        metadatos += "Colecciones:\n";
        for (Document listCollection : dbConnection.getDatabase().listCollections()) {
            metadatos += listCollection.toJson() + "\n";
        }
        return metadatos;
    }

    private void visualizarDatos() {
        System.out.println(extraerMetadatos());
    }

    private void exportarDatos() {
        try {
            File carpeta = new File("datos_exportados");
            carpeta.mkdirs();
            if (!carpeta.exists()) {
                System.out.println("Error: fallo al crear carpeta de salida");
                return;
            }

            // abrir archivo
            FileOutputStream fos = new FileOutputStream(new File(carpeta, "metadatos.txt"));

            // escribir datos
            fos.write(extraerMetadatos().getBytes());

            // cerrar archivo
            fos.close();

            System.out.println("Metadatos exportados correctamente.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
