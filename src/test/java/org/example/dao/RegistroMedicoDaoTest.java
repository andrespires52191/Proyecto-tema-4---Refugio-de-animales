package org.example.dao;

import org.example.models.Animal;
import org.example.models.AnimalEstado;
import org.example.models.RegistroMedico;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistroMedicoDaoTest {
    @Test
    void testConjunto() throws Exception {
        AnimalDao animalDao = new AnimalDao();
        RegistroMedicoDao registroMedicoDao = new RegistroMedicoDao();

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
        animal = animalDao.findById(animal.getId());

        LocalDate fechaInicio = LocalDate.parse("2023-01-02");
        LocalDate fechaFin = LocalDate.parse("2023-01-10");
        String comentarios = "Vacunación completa";
        RegistroMedico registroMedico = new RegistroMedico(animal.getId(), fechaInicio, fechaFin, comentarios);

        // Crear registro médico para el adoptante y comprobar que se crea correctamente
        registroMedicoDao.create(registroMedico);
        registroMedico = registroMedicoDao.findByAnimal(animal).get(0);
        assertEquals(comentarios, registroMedico.getComentarios());

        // Actualizar y comprobar que se actualiza correctamente
        String nuevoComentario = "Desparasitación";
        registroMedico.setComentarios(nuevoComentario);
        registroMedicoDao.update(registroMedico);
        registroMedico = registroMedicoDao.findByAnimal(animal).get(0);
        assertEquals(nuevoComentario, registroMedico.getComentarios());

        // Borrar y comprobar que se borra correctamente
        registroMedicoDao.delete(registroMedico.getObjectId());
        assertEquals(0, registroMedicoDao.findByAnimal(animal).size());
    }
}
