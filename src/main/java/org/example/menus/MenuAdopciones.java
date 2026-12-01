package org.example.menus;

import org.example.dao.AdopcionDao;
import org.example.dao.AdoptanteDao;
import org.example.dao.AnimalDao;
import org.example.models.Adopcion;
import org.example.models.AdopcionEstado;
import org.example.models.Adoptante;
import org.example.models.Animal;
import org.example.utils.ExportadorJSON;
import org.example.utils.ExportadorXML;

import java.time.LocalDate;
import java.util.List;

import static org.example.utils.EntradaDatos.preguntar;

public class MenuAdopciones {
    private final AdopcionDao adopcionDao;
    private final AnimalDao animalDao;
    private final AdoptanteDao adoptanteDao;

    public MenuAdopciones(AdopcionDao adopcionDao) {
        this(adopcionDao, null, null);
    }

    public MenuAdopciones(AdopcionDao adopcionDao, AnimalDao animalDao, AdoptanteDao adoptanteDao) {
        this.adopcionDao = adopcionDao;
        this.animalDao = animalDao;
        this.adoptanteDao = adoptanteDao;

        //Gestión de las adopciones (altas, bajas, modificaciones, visualización de las adopciones
        //y de las personas y animales asociados, posibilidad de registrar solicitudes y modificar su
        //estado).

        final String MENU = "1) Listado de adopciones\n" +
                "2) Consultar solicitudes por estado\n" +
                "3) Consultar solicitudes por animal\n" +
                "4) Consultar solicitudes por adoptante\n" +
                "5) Crear solicitud de adopción\n" +
                "6) Modificar solicitud de adopción\n" +
                "7) Eliminar solicitud de adopción\n" +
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
                    listarAdopciones();
                    break;
                case 2:
                    consultarPorEstado();
                    break;
                case 3:
                    consultarPorAnimal();
                    break;
                case 4:
                    consultarPorAdoptante();
                    break;
                case 5:
                    crearSolicitud();
                    break;
                case 6:
                    modificarSolicitud();
                    break;
                case 7:
                    eliminarSolicitud();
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

    private Adopcion buscarAdopcion() {
        listarAdopciones();
        System.out.println();

        Adopcion adopcion = null;
        try {
            int id = Integer.parseInt(preguntar("Introduzca el ID de la adopción (obligatorio): "));
            adopcion = adopcionDao.findById(id);
        } catch (Exception e) {
            System.out.println("Error al buscar la adopción: " + e.getMessage());
        }
        return adopcion;
    }

    private Animal buscarAnimal() {
        List<Animal> animales = animalDao.findAll();
        if (animales.isEmpty()) {
            System.out.println("Aún no hay animales registrados");
        } else {
            System.out.println("Animales registrados en el refugio:");
            for (Animal animal : animales) {
                System.out.println(animal);
            }
        }
        System.out.println();

        Animal animal = null;
        try {
            int id = Integer.parseInt(preguntar("Introduzca el ID del animal (obligatorio): "));
            animal = animalDao.findById(id);
        } catch (Exception e) {
            System.out.println("Error al buscar el animal: " + e.getMessage());
        }
        return animal;
    }

    private Adoptante buscarAdoptante() {
        List<Adoptante> adoptantes = adoptanteDao.findAll();
        if (adoptantes.isEmpty()) {
            System.out.println("Aún no hay adoptantes registrados");
        } else {
            System.out.println("Adoptantes registrados en el refugio:");
            for (Adoptante adoptante : adoptantes) {
                System.out.println(adoptante);
            }
        }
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

    private void listarAdopciones() {
        List<Adopcion> adopciones = adopcionDao.findAll();
        if (adopciones.isEmpty()) {
            System.out.println("Aún no hay solicitudes de adopción");
        } else {
            System.out.println("Solicitudes de adopción registradas en el refugio:");
            for (Adopcion adopcion : adopciones) {
                System.out.println(adopcion);
            }
        }
    }

    private void consultarPorEstado() {
        try {
            AdopcionEstado estado = AdopcionEstado.valueOf(preguntar(
                    "Estado de la adopción (PENDIENTE, APROBADA, RECHAZADA): ").toUpperCase());

            List<Adopcion> adopciones = adopcionDao.findByEstado(estado);
            if (adopciones.isEmpty()) {
                System.out.println("No hay solicitudes con el estado " + estado);
                return;
            }
            for (Adopcion adopcion : adopciones) {
                System.out.println(adopcion);
            }
        } catch (Exception e) {
            System.out.println("Error al consultar las solicitudes: " + e.getMessage());
        }
    }

    private void consultarPorAnimal() {
        Animal animal = buscarAnimal();
        if (animal == null) {
            System.out.println("Animal no encontrado");
            return;
        }

        List<Adopcion> adopciones = adopcionDao.findByAnimal(animal);
        if (adopciones.isEmpty()) {
            System.out.println("Aún no hay solicitudes para este animal");
            return;
        }
        for (Adopcion adopcion : adopciones) {
            System.out.println(adopcion);
        }
    }

    private void consultarPorAdoptante() {
        Adoptante adoptante = buscarAdoptante();
        if (adoptante == null) {
            System.out.println("Adoptante no encontrado");
            return;
        }

        List<Adopcion> adopciones = adopcionDao.findByAdoptante(adoptante);
        if (adopciones.isEmpty()) {
            System.out.println("Aún no hay solicitudes para este adoptante");
            return;
        }
        for (Adopcion adopcion : adopciones) {
            System.out.println(adopcion);
        }
    }

    private Adopcion pedirDatosAdopcion() {
        listarAdopciones();
        System.out.println();

        Adopcion adopcion = null;
        try {
            Animal animal = buscarAnimal();
            if (animal == null) {
                System.out.println("Animal no encontrado");
                return null;
            }

            Adoptante adoptante = buscarAdoptante();
            if (adoptante == null) {
                System.out.println("Adoptante no encontrado");
                return null;
            }

            LocalDate fechaSolicitud = LocalDate.parse(preguntar("Fecha de solicitud (YYYY-MM-DD): "));

            AdopcionEstado estado = AdopcionEstado.valueOf(preguntar("Estado de la adopción (PENDIENTE, APROBADA, RECHAZADA): ").toUpperCase());

            LocalDate fechaResolucion = null;
            if (estado != AdopcionEstado.PENDIENTE) {
                fechaResolucion = LocalDate.parse(preguntar("Fecha de resolución (YYYY-MM-DD): "));
                if (fechaResolucion.isBefore(fechaSolicitud)) {
                    System.out.println("La fecha de resolución no puede ser anterior a la fecha de solicitud");
                    return null;
                }
            }

            String observaciones = preguntar("Observaciones (opcional): ");

            String seguimiento = preguntar("Seguimiento de la adopción (opcional): ");

            adopcion = new Adopcion(animal.getId(), adoptante.getId(), fechaSolicitud,
                    fechaResolucion, estado, observaciones, seguimiento);
        } catch (Exception e) {
//            throw new Exception(e);
        }
        return adopcion;
    }

    private void crearSolicitud() {
        Adopcion adopcion = pedirDatosAdopcion();
        if (adopcion == null) {
            System.out.println("Datos no válidos, no se puede crear la solicitud");
            return;
        }

        try {
            adopcionDao.create(adopcion);
            System.out.println("Solicitud de adopción creada correctamente");
        } catch (Exception e) {
            System.out.println("Error al crear la solicitud de adopción: " + e.getMessage());
        }
    }

    private void modificarSolicitud() {
        Adopcion adopcion = buscarAdopcion();
        if (adopcion == null) {
            System.out.println("Adopción no encontrada");
            return;
        }

        Adopcion datosAdopcion = pedirDatosAdopcion();
        if (datosAdopcion == null) {
            System.out.println("Datos no válidos, no se puede modificar la solicitud");
            return;
        }

        adopcion.setAnimalId(datosAdopcion.getAnimalId());
        adopcion.setAdoptanteId(datosAdopcion.getAdoptanteId());
        adopcion.setFechaSolicitud(datosAdopcion.getFechaSolicitud());
        adopcion.setFechaResolucion(datosAdopcion.getFechaResolucion());
        adopcion.setEstado(datosAdopcion.getEstado());
        adopcion.setObservaciones(datosAdopcion.getObservaciones());
        adopcion.setSeguimiento(datosAdopcion.getSeguimiento());

        try {
            adopcionDao.update(adopcion);
            System.out.println("Solicitud de adopción modificada correctamente");
        } catch (Exception e) {
            System.out.println("Error al modificar la solicitud de adopción: " + e.getMessage());
        }
    }

    private void eliminarSolicitud() {
        // Se podrá optar por eliminar los documentos y/o por marcarlos como eliminados,
        // teniendo en cuenta las referencias existentes entre las diferentes colecciones.
        Adopcion adopcion = buscarAdopcion();
        if (adopcion == null) {
            System.out.println("Adopción no encontrada");
            return;
        }

        try {
            adopcionDao.delete(adopcion.getId());
            System.out.println("Adopción eliminada correctamente");
        } catch (Exception e) {
            System.out.println("Error al eliminar la adopción: " + e.getMessage());
        }
    }

    private void exportarXML() {
        if (ExportadorXML.exportar("adopciones.xml", adopcionDao.findAll(), Adopcion.class)) {
            System.out.println("Exportado con éxito.");
        } else {
            System.out.println("Fallo al exportar.");
        }
    }

    private void exportarJSON() {
        if (ExportadorJSON.exportar("adopciones.json", adopcionDao.findAll())) {
            System.out.println("Exportado con éxito.");
        } else {
            System.out.println("Fallo al exportar.");
        }
    }
}
