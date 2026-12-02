package org.example.utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.logging.*;

public class Logger {
    static java.util.logging.Logger rootLogger = LogManager.getLogManager().getLogger("");

    public static void iniciar() {
        // Quitar salidas por consola
        for (Handler handler : rootLogger.getHandlers()) {
            rootLogger.removeHandler(handler);
        }
        // Configurar guardado de logs
        try {
            // Redirigir System.err a un archivo de log.
            // En especial por mensajes provenientes de XStream.
            PrintStream errStream = new PrintStream(new FileOutputStream("debug.log", true));
            System.setErr(errStream);

            // Archivo log (true = añade sin borrar lo anterior)
            FileHandler fileHandler = new FileHandler("debug.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            // Nivel de logs deseado
            rootLogger.setLevel(Level.INFO);
            fileHandler.setLevel(Level.INFO);
            rootLogger.addHandler(fileHandler);
        } catch (IOException e) {
            System.err.println("No se pudo crear el archivo de logs: " + e.getMessage());
        }
    }

    public static void error(Exception e) {
        rootLogger.log(Level.SEVERE, "Error capturado", e);
    }
}
