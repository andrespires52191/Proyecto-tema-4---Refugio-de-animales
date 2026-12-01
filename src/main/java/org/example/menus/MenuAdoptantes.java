package org.example.menus;

import org.example.dao.AdopcionDao;
import org.example.dao.AdoptanteDao;
import org.example.models.Adopcion;
import org.example.models.Adoptante;
import org.example.utils.ExportadorJSON;
import org.example.utils.ExportadorXML;

import java.time.LocalDate;
import java.util.List;

import static org.example.utils.EntradaDatos.preguntar;

public class MenuAdoptantes {
    private final AdoptanteDao adoptanteDao;
    private final AdopcionDao adopcionDao;

    public MenuAdoptantes(AdoptanteDao adoptanteDao, AdopcionDao adopcionDao) {
        this.adoptanteDao = adoptanteDao;
        this.adopcionDao = adopcionDao;

        //Gestión de los adoptantes (altas, bajas, modificaciones, visualización de los adoptantes y
        //consulta de sus solicitudes y adopciones).

        //Listado de adoptantes que se han registrado en el refugio. De cada adoptante se
        //debe registrar el DNI/NIE, nombre, apellidos, teléfono de contacto, dirección, email,
        //fecha de registro y preferencias de adopción. Además, por cada adoptante se deberán
        //poder consultar sus solicitudes y adopciones. Posibilidad de exportar dichos datos
        //como fichero XML y JSON.

        final String MENU = "1) Listado de adoptantes\n" +
                "2) Consultar adoptante por DNI\n" +
                "3) Consultar adoptante por nombre\n" +
                "4) Consultar adoptante por apellidos\n" +
                "5) Alta de adoptante\n" +
                "6) Baja de adoptante\n" +
                "7) Modificación de adoptante\n" +
                "8) Exportar datos a XML\n" +
                "9) Exportar datos a JSON\n" +
                "10) Volver al menú principal";

        int accion = -1;
        while (accion != 10) {
            try {
                accion = Integer.parseInt(preguntar("Elija una opción:\n" + MENU + "\n\nAcción: "));
            } catch (NumberFormatException e) {
                accion = -1;
            }

            switch (accion) {
                case 1:
                    listarAdoptantes();
                    break;
                case 2:
                    consultarPorDNI();
                    break;
                case 3:
                    consultarPorNombre();
                    break;
                case 4:
                    consultarPorApellidos();
                    break;
                case 5:
                    alta();
                    break;
                case 6:
                    baja();
                    break;
                case 7:
                    modificar();
                    break;
                case 8:
                    exportarXML();
                    break;
                case 9:
                    exportarJSON();
                    break;
                case 10:
                    // Volver al menú principal
                    break;
                default:
                    System.out.println("Acción no válida");
            }

            System.out.println();
        }
    }

    private Adoptante buscarAdoptante() {
        listarAdoptantes();
        System.out.println();

        Adoptante adoptante = null;
        try {
            int id = Integer.parseInt(preguntar("Introduzca el ID del adoptante (obligatorio): "));
            adoptante = adoptanteDao.findById(id);
        } catch (Exception e) {
            System.out.println("Error al buscar el adoptante: " + e.getMessage());
        }
        return adoptante;
    }

    private Adoptante pedirDatosAdoptante() {
        listarAdoptantes();
        System.out.println();

        Adoptante adoptante = null;
        try {
            String dni = preguntar("DNI del adoptante (12345678X): ").toUpperCase();
            if (!dni.matches("^[0-9]{8}[A-Z]$")) {
                System.out.println("DNI no válido");
                return null;
            }

            String nombre = preguntar("Nombre del adoptante (obligatorio): ");
            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío");
                return null;
            }

            String apellidos = preguntar("Apellidos del adoptante (obligatorio): ");
            if (apellidos.isEmpty()) {
                System.out.println("Los apellidos no pueden estar vacíos");
                return null;
            }

            String telefono = preguntar("Teléfono de contacto (obligatorio): ");
            if (telefono.isEmpty()) {
                System.out.println("El teléfono no puede estar vacío");
                return null;
            }

            String direccion = preguntar("Dirección del adoptante (obligatorio): ");
            if (direccion.isEmpty()) {
                System.out.println("La dirección no puede estar vacía");
                return null;
            }

            String email = preguntar("Email del adoptante (_@_): ");
            if (!email.contains("@")) {
                System.out.println("Introduzca un email válido");
                return null;
            }

            LocalDate fechaRegistro = LocalDate.parse(preguntar("Fecha de registro (YYYY-MM-DD): "));

            String preferenciasAdopcion = preguntar("Preferencias de adopción (opcional): ");

            adoptante = new Adoptante(dni, nombre, apellidos, telefono, direccion,
                    email, fechaRegistro, preferenciasAdopcion);
        } catch (Exception e) {
            System.out.println("Error al introducir los datos del adoptante: " + e.getMessage());
        }
        return adoptante;
    }

    private void listarAdoptantes() {
        List<Adoptante> adoptantes = adoptanteDao.findAll();
        if (adoptantes.isEmpty()) {
            System.out.println("Aún no hay adoptantes registrados");
        } else {
            System.out.println("Adoptantes registrados en el refugio:");
            for (Adoptante adoptante : adoptantes) {
                System.out.println(adoptante);
            }
        }
    }

    private void consultarPorDNI() {
        String dni = preguntar("Introduzca el DNI del adoptante (obligatorio): ").toUpperCase();
        if (!dni.matches("^[0-9]{8}[A-Z]$")) {
            System.out.println("DNI no válido");
            return;
        }

        Adoptante adoptante = adoptanteDao.findByDNI(dni);
        if (adoptante == null) {
            System.out.println("No se ha encontrado ningún adoptante con ese DNI");
        } else {
            System.out.println("Adoptante encontrado:");
            System.out.println(adoptante);
        }
    }

    private void consultarPorNombre() {
        String nombre = preguntar("Introduzca el nombre del adoptante (obligatorio): ");
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío");
            return;
        }

        List<Adoptante> adoptantes = adoptanteDao.findByNombre(nombre);
        if (adoptantes.isEmpty()) {
            System.out.println("No se han encontrado adoptantes con ese nombre");
        } else {
            System.out.println("Adoptantes encontrados:");
            for (Adoptante adoptante : adoptantes) {
                System.out.println(adoptante);
            }
        }
    }

    private void consultarPorApellidos() {
        String apellidos = preguntar("Introduzca los apellidos del adoptante (obligatorio): ");
        if (apellidos.isEmpty()) {
            System.out.println("Los apellidos no pueden estar vacíos");
            return;
        }

        List<Adoptante> adoptantes = adoptanteDao.findByApellidos(apellidos);
        if (adoptantes.isEmpty()) {
            System.out.println("No se han encontrado adoptantes con esos apellidos");
        } else {
            System.out.println("Adoptantes encontrados:");
            for (Adoptante adoptante : adoptantes) {
                System.out.println(adoptante);
            }
        }
    }

    private void alta() {
        Adoptante adoptante = pedirDatosAdoptante();
        if (adoptante == null) {
            System.out.println("Datos no válidos, no se puede dar de alta al adoptante");
            return;
        }

        try {
            adoptanteDao.create(adoptante);
            System.out.println("Adoptante creado correctamente");
        } catch (Exception e) {
            System.out.println("Error al crear el adoptante: " + e.getMessage());
        }
    }

    private void baja() {
        // Se podrá optar por eliminar los documentos y/o por marcarlos como eliminados,
        // teniendo en cuenta las referencias existentes entre las diferentes colecciones.
        Adoptante adoptante = buscarAdoptante();
        if (adoptante == null) {
            System.out.println("Adoptante no encontrado");
            return;
        }

        try {
            // Eliminar adopciones asociadas al adoptante antes de eliminarlo
            for (Adopcion adopcion : adopcionDao.findByAdoptante(adoptante)) {
                adopcionDao.delete(adopcion.getId());
            }

            // Eliminar el adoptante
            adoptanteDao.delete(adoptante.getId());

            System.out.println("Adoptante eliminado correctamente");
        } catch (Exception e) {
            System.out.println("Error al eliminar el adoptante: " + e.getMessage());
        }
    }

    private void modificar() {
        Adoptante adoptante = buscarAdoptante();
        if (adoptante == null) {
            System.out.println("Adoptante no encontrado");
            return;
        }

        Adoptante datosAdoptante = pedirDatosAdoptante();
        if (datosAdoptante == null) {
            System.out.println("Datos no válidos, no se puede modificar el adoptante");
            return;
        }

        adoptante.setDni(datosAdoptante.getDni());
        adoptante.setNombre(datosAdoptante.getNombre());
        adoptante.setApellidos(datosAdoptante.getApellidos());
        adoptante.setTelefono(datosAdoptante.getTelefono());
        adoptante.setDireccion(datosAdoptante.getDireccion());
        adoptante.setEmail(datosAdoptante.getEmail());
        adoptante.setFechaRegistro(datosAdoptante.getFechaRegistro());
        adoptante.setPreferenciasAdopcion(datosAdoptante.getPreferenciasAdopcion());

        try {
            adoptanteDao.update(adoptante);
            System.out.println("Adoptante modificado correctamente");
        } catch (Exception e) {
            System.out.println("Error al modificar el adoptante: " + e.getMessage());
        }
    }

    private void exportarXML() {
        if (ExportadorXML.exportar("adoptantes.xml", adoptanteDao.findAll(), Adoptante.class)) {
            System.out.println("Exportado con éxito.");
        } else {
            System.out.println("Fallo al exportar.");
        }
    }

    private void exportarJSON() {
        if (ExportadorJSON.exportar("adoptantes.json", adoptanteDao.findAll())) {
            System.out.println("Exportado con éxito.");
        } else {
            System.out.println("Fallo al exportar.");
        }
    }
}
