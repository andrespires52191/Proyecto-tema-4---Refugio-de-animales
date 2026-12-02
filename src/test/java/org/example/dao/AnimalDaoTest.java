package org.example.dao;

import org.example.models.Animal;
import org.example.models.AnimalEstado;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AnimalDaoTest {
    @Test
    void testConjunto() throws Exception {
        AnimalDao animalDao = new AnimalDao();

        String nombre = "Firulais";
        String especie = "Perro";
        String raza = "Labrador";
        int edad = 3;
        String sexo = "Macho";
        String descripcion = "Perro muy amigable";
        LocalDate fechaIngreso = LocalDate.parse("2023-01-01");
        AnimalEstado estado = AnimalEstado.DISPONIBLE;
        Animal animal = new Animal(nombre, especie, raza, edad, sexo, descripcion, fechaIngreso, estado);

        // Crear y comprobar que se crea correctamente
        animalDao.create(animal);
        animal = animalDao.findById(animal.getId());
        assertEquals(nombre, animal.getNombre());

        // Actualizar y comprobar que se actualiza correctamente
        assertEquals(edad, animal.getEdad());
        int nuevaEdad = 10;
        animal.setEdad(nuevaEdad);
        animalDao.update(animal);
        animal = animalDao.findById(animal.getId());
        assertEquals(nuevaEdad, animal.getEdad());

        // Borrar y comprobar que se borra correctamente
        animalDao.delete(animal.getId());
        assertNull(animalDao.findById(animal.getId()));
    }
}
