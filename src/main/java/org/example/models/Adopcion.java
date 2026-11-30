package org.example.models;

import java.time.LocalDate;

public class Adopcion {
    //Adopciones (número identificador de la adopción, animal asociado, adoptante asociado,
    //fecha de solicitud, fecha de resolución, estado, observaciones y seguimiento).

    //Listado de adopciones gestionadas por el refugio. Cada adopción tendrá asociada
    //un animal, una persona adoptante, una fecha de solicitud, una fecha de resolución si
    //la hubiera, un estado (pendiente, aprobada o rechazada) y observaciones. Además,
    //se deberá poder registrar un seguimiento de las adopciones aprobadas. Posibilidad de
    //exportar dichos datos como fichero XML y JSON.

    String objectId;
    int id;
    int animalId;
    int adoptanteId;
    LocalDate fechaSolicitud;
    LocalDate fechaResolucion;
    AdopcionEstado estado; // PENDIENTE, APROBADA, RECHAZADA
    String observaciones;
    String seguimiento;

    public Adopcion(int animalId, int adoptanteId, LocalDate fechaSolicitud, LocalDate fechaResolucion, AdopcionEstado estado, String observaciones, String seguimiento) {
        this.animalId = animalId;
        this.adoptanteId = adoptanteId;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaResolucion = fechaResolucion;
        this.estado = estado;
        this.observaciones = observaciones;
        this.seguimiento = seguimiento;
    }

    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnimalId() {
        return animalId;
    }

    public void setAnimalId(int animalId) {
        this.animalId = animalId;
    }

    public int getAdoptanteId() {
        return adoptanteId;
    }

    public void setAdoptanteId(int adoptanteId) {
        this.adoptanteId = adoptanteId;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public LocalDate getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(LocalDate fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public AdopcionEstado getEstado() {
        return estado;
    }

    public void setEstado(AdopcionEstado estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getSeguimiento() {
        return seguimiento;
    }

    public void setSeguimiento(String seguimiento) {
        this.seguimiento = seguimiento;
    }

    @Override
    public String toString() {
        return "Adopcion{" +
                "objectId='" + objectId + '\'' +
                ", id=" + id +
                ", animalId=" + animalId +
                ", adoptanteId=" + adoptanteId +
                ", fechaSolicitud=" + fechaSolicitud +
                ", fechaResolucion=" + fechaResolucion +
                ", estado=" + estado +
                ", observaciones='" + observaciones + '\'' +
                ", seguimiento='" + seguimiento + '\'' +
                '}';
    }
}
