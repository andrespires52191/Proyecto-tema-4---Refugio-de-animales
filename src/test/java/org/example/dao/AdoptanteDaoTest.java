package org.example.dao;

import org.example.models.Adoptante;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AdoptanteDaoTest {
    @Test
    void testConjunto() throws Exception {
        AdoptanteDao adoptanteDao = new AdoptanteDao();

        String dni = "12345678A";
        String nombre = "Juan";
        String apellidos = "Pérez";
        String telefono = "123456789";
        String direccion = "Calle Falsa 123";
        String email = "email@email.com";
        LocalDate fechaRegistro = LocalDate.parse("2023-01-01");
        String preferenciasAdopcion = "Perros, Gatos";
        Adoptante adoptante = new Adoptante(dni, nombre, apellidos, telefono, direccion, email, fechaRegistro, preferenciasAdopcion);

        // Crear y comprobar que se crea correctamente
        adoptanteDao.create(adoptante);
        adoptante = adoptanteDao.findByDNI(dni);
        assertEquals(dni, adoptante.getDni());

        // Actualizar y comprobar que se actualiza correctamente
        assertEquals(telefono, adoptante.getTelefono());
        String nuevoTelefono = "987654321";
        adoptante.setTelefono(nuevoTelefono);
        adoptanteDao.update(adoptante);
        adoptante = adoptanteDao.findByDNI(dni);
        assertEquals(nuevoTelefono, adoptante.getTelefono());

        // Borrar y comprobar que se borra correctamente
        adoptanteDao.delete(adoptante.getId());
        adoptante = adoptanteDao.findById(adoptante.getId());
        assertNull(adoptante);
    }
}
