package com.reservacode.model;

import java.time.LocalDate;

public class Reserva {

    private int id;
    private int usuarioId;
    private int recursoId;
    private LocalDate fecha;

    public Reserva() {
    }

    public Reserva(int id, int usuarioId, int recursoId, LocalDate fecha) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.recursoId = recursoId;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public int getRecursoId() {
        return recursoId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setRecursoId(int recursoId) {
        this.recursoId = recursoId;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}