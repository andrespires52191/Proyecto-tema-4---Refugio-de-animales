package org.example.menus;

import org.example.dao.RefugioDao;
import org.example.models.Refugio;

import java.time.LocalDate;

import static org.example.utils.EntradaDatos.preguntar;

public class MenuRefugio {
    private final RefugioDao refugioDao;

    public MenuRefugio(RefugioDao refugioDao) {
        this.refugioDao = refugioDao;


        //Visualización de un menú principal con los datos más relevantes del refugio (por ejemplo
        //nombre, fecha de apertura, dirección, CIF, información de contacto...).

        //Refugio (visualización y modificación de los datos del refugio: razón social, CIF, dirección,
        //información de contacto...).

// Refugio(String nombre, LocalDate fechaApertura, String informacionContacto, String cif, String razonSocial, String direccion)

        final String MENU = "1) Visualizar datos del refugio\n" +
                "2) Modificar datos del refugio\n" +
                "3) Volver al menú principal";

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
                    modificarDatos();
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

    private void visualizarDatos() {
        Refugio refugio = refugioDao.leerDatosRefugio();
        if (refugio == null) {
            System.out.println("Todavía no hay datos del refugio.");
            return;
        }
        System.out.println("Datos del refugio:");
        System.out.println("Nombre: " + refugio.getNombre());
        System.out.println("Fecha de apertura: " + refugio.getFechaApertura());
        System.out.println("Información de contacto: " + refugio.getInformacionContacto());
        System.out.println("CIF: " + refugio.getCif());
        System.out.println("Razón social: " + refugio.getRazonSocial());
        System.out.println("Dirección: " + refugio.getDireccion());
    }

    private void modificarDatos() {
        System.out.println("Datos actuales del refugio:");
        visualizarDatos();

        System.out.println();
        System.out.println("Introduzca los nuevos datos: ");

        String nombre = preguntar("Nombre (obligatorio): ");
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        LocalDate fechaApertura;
        try {
            fechaApertura = LocalDate.parse(preguntar("Fecha de apertura (YYYY-MM-DD): "));
        } catch (Exception e) {
            System.out.println("Formato de fecha no válido.");
            return;
        }
        String cif = preguntar("CIF (obligatorio): ");
        if (cif.isEmpty()) {
            System.out.println("El CIF no puede estar vacío.");
            return;
        }
        String razonSocial = preguntar("Razón social (obligatorio): ");
        if (razonSocial.isEmpty()) {
            System.out.println("La razón social no puede estar vacía.");
            return;
        }
        String direccion = preguntar("Dirección (obligatorio): ");
        if (direccion.isEmpty()) {
            System.out.println("La dirección no puede estar vacía.");
            return;
        }
        String informacionContacto = preguntar("Información de contacto (obligatorio): ");
        if (informacionContacto.isEmpty()) {
            System.out.println("La información de contacto no puede estar vacía.");
            return;
        }

        Refugio refugio = new Refugio(nombre, fechaApertura, informacionContacto, cif, razonSocial, direccion);

        try {
            refugioDao.modificarDatosRefugio(refugio);
            System.out.println("Datos del refugio actualizados correctamente.");
        } catch (Exception e) {
            System.out.println("Error al actualizar los datos del refugio: " + e.getMessage());
        }
    }
}
