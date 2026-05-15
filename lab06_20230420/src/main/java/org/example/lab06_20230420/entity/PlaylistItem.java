package org.example.lab06_20230420.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class PlaylistItem{

    private Cancion cancion;
    public Cancion getCancion() {
        return cancion;
    }
    public void setCancion(Cancion cancion) {
        this.cancion = cancion;
    }

    private LocalDateTime fechaAgregado;
    public LocalDateTime getFechaAgregado() {
        return fechaAgregado;
    }
    public void setFechaAgregado(LocalDateTime fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }

    private String estado; // "Agregado" o "Eliminado"
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public PlaylistItem(){}
}
