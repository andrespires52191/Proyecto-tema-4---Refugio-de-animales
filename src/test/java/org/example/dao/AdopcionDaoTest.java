package org.example.dao;

import org.example.models.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AdopcionDaoTest {
    @Test
    void testConjunto() throws Exception {
        AdopcionDao adopcionDao = new AdopcionDao();
        AnimalDao animalDao = new AnimalDao();
        AdoptanteDao adoptanteDao = new AdoptanteDao();

        String nombre = "Firulais";
        String especie = "Perro";
        String raza = "Labrador";
        int edad = 3;
        String sexo = "Macho";
        String descripcion = "Perro muy amigable";
        LocalDate fechaIngreso = LocalDate.parse("2023-01-01");
        AnimalEstado estado = AnimalEstado.DISPONIBLE;
        Animal animal = new Animal(nombre, especie, raza, edad, sexo, descripcion, fechaIngreso, estado);
        animalDao.create(animal);

        String dni = "12345678A";
        String nombre2 = "Juan";
        String apellidos = "Pérez";
        String telefono = "123456789";
        String direccion = "Calle Falsa 123";
        String email = "email@email.com";
        LocalDate fechaRegistro = LocalDate.parse("2023-01-01");
        String preferenciasAdopcion = "Perros, Gatos";
        Adoptante adoptante = new Adoptante(dni, nombre2, apellidos, telefono, direccion, email, fechaRegistro, preferenciasAdopcion);
        adoptanteDao.create(adoptante);

        LocalDate fechaSolicitud = LocalDate.parse("2023-01-01");
        LocalDate fechaResolucion = LocalDate.parse("2023-01-02");
        AdopcionEstado estadoAdopcion = AdopcionEstado.PENDIENTE;
        String observaciones = "Observaciones de prueba";
        String seguimiento = "Seguimiento de prueba";
        Adopcion adopcion = new Adopcion(animal.getId(), adoptante.getId(), fechaSolicitud, fechaResolucion, estadoAdopcion, observaciones, seguimiento);

        // Crear y comprobar que se crea correctamente
        adopcionDao.create(adopcion);
        adopcion = adopcionDao.findById(adopcion.getId());
        assertEquals(animal.getId(), adopcion.getAnimalId());
        assertEquals(adoptante.getId(), adopcion.getAdoptanteId());

        // Actualizar y comprobar que se actualiza correctamente
        String nuevasObservaciones = "Nuevas observaciones";
        adopcion.setObservaciones(nuevasObservaciones);
        adopcionDao.update(adopcion);
        adopcion = adopcionDao.findById(adopcion.getId());
        assertEquals(nuevasObservaciones, adopcion.getObservaciones());

        // Borrar y comprobar que se borra correctamente
        adopcionDao.delete(adopcion.getId());
        adopcion = adopcionDao.findById(adopcion.getId());
        assertNull(adopcion);
    }
}