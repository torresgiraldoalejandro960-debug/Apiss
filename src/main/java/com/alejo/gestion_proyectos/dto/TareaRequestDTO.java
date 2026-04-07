package com.alejo.gestion_proyectos.dto;

public class TareaRequestDTO {
    private String nombre;
    private String tipo;
    private String estado;
    private String tiempoLimite;
    private int proyectoId;
    private int personaId;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTiempoLimite() {
        return tiempoLimite;
    }

    public void setTiempoLimite(String tiempoLimite) {
        this.tiempoLimite = tiempoLimite;
    }

    public int getProyectoId() {
        return proyectoId;
    }

    public void setProyectoId(int proyectoId) {
        this.proyectoId = proyectoId;
    }

    public int getPersonaId() {
        return personaId;
    }

    public void setPersona_id(int personaId) {
        this.personaId = personaId;
    }
}
