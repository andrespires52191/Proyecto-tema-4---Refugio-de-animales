package org.example.menus;

import org.example.dao.AdopcionDao;
import org.example.dao.AnimalDao;
import org.example.dao.RegistroMedicoDao;
import org.example.models.Adopcion;
import org.example.models.Animal;
import org.example.models.AnimalEstado;
import org.example.models.RegistroMedico;
import org.example.utils.ExportadorJSON;
import org.example.utils.ExportadorXML;

import java.time.LocalDate;
import java.util.List;

import static org.example.utils.EntradaDatos.preguntar;

public class MenuAnimales {
    private final AnimalDao animalDao;
    private final RegistroMedicoDao registroMedicoDao;
    private final AdopcionDao adopcionDao;

    public MenuAnimales(AnimalDao animalDao, RegistroMedicoDao registroMedicoDao, AdopcionDao adopcionDao) {
        this.animalDao = animalDao;
        this.registroMedicoDao = registroMedicoDao;
        this.adopcionDao = adopcionDao;

        //Gestión de los animales (altas, bajas, modificaciones, visualización de los animales y sus
        //características, consulta del historial médico).

        final String MENU = "1) Listado de animales\n" +
                "2) Consultar animales por nombre\n" +
                "3) Consultar animales por raza\n" +
                "4) Consultar animales por estado\n" +
                "5) Alta de animal\n" +
                "6) Baja de animal\n" +
                "7) Modificación de animal\n" +
                "8) Ver historial médico del animal\n" +
                "9) Introducir registro médico de animal\n" +
                "10) Exportar datos a XML\n" +
                "11) Exportar datos a JSON\n" +
                "12) Volver al menú principal";

        int accion = -1;
        while (accion != 12) {
            try {
                accion = Integer.parseInt(preguntar("Elija una opción:\n" + MENU + "\n\nAcción: "));
            } catch (NumberFormatException e) {
                accion = -1;
            }

            switch (accion) {
                case 1:
                    listarAnimales();
                    break;
                case 2:
                    consultarPorNombre();
                    break;
                case 3:
                    consultarPorRaza();
                    break;
                case 4:
                    consultarPorEstado();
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
                    listarHistorial();
                    break;
                case 9:
                    introducirRegistro();
                    break;
                case 10:
                    exportarXML();
                    break;
                case 11:
                    exportarJSON();
                    break;
                case 12:
                    // Volver al menú principal
                    break;
                default:
                    System.out.println("Acción no válida");
            }

            System.out.println();
        }
    }

    private Animal buscarAnimal() {
        listarAnimales();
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

    private Animal pedirDatosAnimal() {
        listarAnimales();
        System.out.println();

        Animal animal = null;
        try {
            String nombre = preguntar("Nombre del animal (obligatorio): ");
            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío");
                return null;
            }

            String especie = preguntar("Especie del animal (obligatorio): ");
            if (especie.isEmpty()) {
                System.out.println("La especie no puede estar vacía");
                return null;
            }

            String raza = preguntar("Raza del animal (obligatorio): ");
            if (raza.isEmpty()) {
                System.out.println("La raza no puede estar vacía");
                return null;
            }

            int edad = Integer.parseInt(preguntar("Edad del animal: "));
            if (edad < 0) {
                System.out.println("Error: La edad no puede ser negativa.");
                return null;
            }

            String sexo = preguntar("Sexo del animal (M/H): ").toUpperCase();
            if (!sexo.equals("M") && !sexo.equals("H")) {
                System.out.println("Error: El sexo debe ser 'M' o 'H'.");
                return null;
            }

            String descripcion = preguntar("Descripción del animal (opcional): ");

            LocalDate fechaIngreso = LocalDate.parse(preguntar("Fecha de ingreso (YYYY-MM-DD): "));

            AnimalEstado estado = AnimalEstado.valueOf(preguntar("Estado del animal (DISPONIBLE, RESERVADO, ADOPTADO, EN_TRATAMIENTO): ").toUpperCase());

            animal = new Animal(nombre, especie, raza, edad, sexo, descripcion, fechaIngreso, estado);
        } catch (Exception e) {
            System.out.println("Error al pedir los datos del animal: " + e.getMessage());
        }
        return animal;
    }

    private void listarAnimales() {
        List<Animal> animales = animalDao.findAll();
        if (animales.isEmpty()) {
            System.out.println("Aún no hay animales registrados");
        } else {
            System.out.println("Animales registrados en el refugio:");
            for (Animal animal : animales) {
                System.out.println(animal);
            }
        }
    }

    private void consultarPorNombre() {
        String nombre = preguntar("Introduzca el nombre del animal a buscar (obligatorio): ");
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío");
            return;
        }
        List<Animal> animales = animalDao.findByNombre(nombre);
        if (animales.isEmpty()) {
            System.out.println("No se han encontrado animales con ese nombre");
        } else {
            System.out.println("Animales encontrados:");
            for (Animal animal : animales) {
                System.out.println(animal);
            }
        }
    }

    private void consultarPorRaza() {
        String raza = preguntar("Introduzca la raza del animal a buscar (obligatorio): ");
        if (raza.isEmpty()) {
            System.out.println("La raza no puede estar vacía");
            return;
        }
        List<Animal> animales = animalDao.findByRaza(raza);
        if (animales.isEmpty()) {
            System.out.println("No se han encontrado animales con esa raza");
        } else {
            System.out.println("Animales encontrados:");
            for (Animal animal : animales) {
                System.out.println(animal);
            }
        }
    }


    private void consultarPorEstado() {
        String estadoStr = preguntar("Introduzca el estado del animal a buscar (DISPONIBLE, RESERVADO, ADOPTADO, EN_TRATAMIENTO): ").toUpperCase();
        AnimalEstado estado;
        try {
            estado = AnimalEstado.valueOf(estadoStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Estado no válido");
            return;
        }
        List<Animal> animales = animalDao.findByEstado(estado);
        if (animales.isEmpty()) {
            System.out.println("No se han encontrado animales con ese estado");
        } else {
            System.out.println("Animales encontrados:");
            for (Animal animal : animales) {
                System.out.println(animal);
            }
        }
    }

    private void alta() {
        Animal animal = pedirDatosAnimal();
        if (animal == null) {
            System.out.println("Datos no válidos, no se puede dar de alta el animal");
            return;
        }

        try {
            animalDao.create(animal);
            System.out.println("Animal creado correctamente");
        } catch (Exception e) {
            System.out.println("Error al crear el animal: " + e.getMessage());
        }
    }

    private void baja() {
        // Se podrá optar por eliminar los documentos y/o por marcarlos como eliminados,
        // teniendo en cuenta las referencias existentes entre las diferentes colecciones.
        Animal animal = buscarAnimal();
        if (animal == null) {
            System.out.println("Animal no encontrado");
            return;
        }

        try {
            // Eliminar adopciones asociadas al animal antes de eliminarlo
            for (Adopcion adopcion : adopcionDao.findByAnimal(animal)) {
                adopcionDao.delete(adopcion.getId());
            }

            // Eliminar registros médicos asociados al animal antes de eliminarlo
            List<RegistroMedico> historial = registroMedicoDao.findByAnimal(animal);
            for (RegistroMedico registroMedico : historial) {
                registroMedicoDao.delete(registroMedico.getObjectId());
            }

            // Eliminar el animal
            animalDao.delete(animal.getId());

            System.out.println("Animal eliminado correctamente");
        } catch (Exception e) {
            System.out.println("Error al eliminar el animal: " + e.getMessage());
        }
    }

    private void modificar() {
        Animal animal = buscarAnimal();
        if (animal == null) {
            System.out.println("Animal no encontrado");
            return;
        }

        Animal datosAnimal = pedirDatosAnimal();
        if (datosAnimal == null) {
            System.out.println("Datos no válidos, no se puede modificar el animal");
            return;
        }

        animal.setNombre(datosAnimal.getNombre());
        animal.setEspecie(datosAnimal.getEspecie());
        animal.setRaza(datosAnimal.getRaza());
        animal.setEdad(datosAnimal.getEdad());
        animal.setSexo(datosAnimal.getSexo());
        animal.setDescripcion(datosAnimal.getDescripcion());
        animal.setFechaIngreso(datosAnimal.getFechaIngreso());
        animal.setEstado(datosAnimal.getEstado());

        try {
            animalDao.update(animal);
            System.out.println("Animal modificado correctamente");
        } catch (Exception e) {
            System.out.println("Error al modificar el animal: " + e.getMessage());
        }
    }

    private void listarHistorial() {
        Animal animal = buscarAnimal();
        if (animal == null) {
            System.out.println("Animal no encontrado");
            return;
        }

        List<RegistroMedico> historial = registroMedicoDao.findByAnimal(animal);
        if (historial.isEmpty()) {
            System.out.println("Aún no hay registros médicos para este animal");
            return;
        }

        for (RegistroMedico registro : historial) {
            System.out.println(registro);
        }
    }

    private void introducirRegistro() {
        Animal animal = buscarAnimal();
        if (animal == null) {
            System.out.println("Animal no encontrado");
            return;
        }

        try {
            LocalDate fechaInicio = LocalDate.parse(preguntar("Fecha de inicio (YYYY-MM-DD): "));
            LocalDate fechaFin = LocalDate.parse(preguntar("Fecha de fin (YYYY-MM-DD): "));
            String comentarios = preguntar("Comentarios (obligatorio): ");
            if (comentarios.isEmpty()) {
                System.out.println("Los comentarios no pueden estar vacíos");
                return;
            }

            RegistroMedico registro = new RegistroMedico(animal.getId(), fechaInicio, fechaFin, comentarios);
            registroMedicoDao.create(registro);
            System.out.println("Entrada de historial médico creada correctamente");
        } catch (Exception e) {
            System.out.println("Error al crear la entrada de historial médico: " + e.getMessage());
        }
    }

    private void exportarXML() {
        if (ExportadorXML.exportar("animales.xml", animalDao.findAll(), Animal.class)
                && ExportadorXML.exportar("historial_medico.xml", registroMedicoDao.findAll(), RegistroMedico.class)) {
            System.out.println("Exportado con éxito.");
        } else {
            System.out.println("Fallo al exportar.");
        }
    }

    private void exportarJSON() {
        if (ExportadorJSON.exportar("animales.json", animalDao.findAll())
                && ExportadorJSON.exportar("historial_medico.json", registroMedicoDao.findAll())
        ) {
            System.out.println("Exportado con éxito.");
        } else {
            System.out.println("Fallo al exportar.");
        }
    }
}
