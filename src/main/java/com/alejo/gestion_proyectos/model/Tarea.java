package com.alejo.gestion_proyectos.model;

public class Tarea {
    private int id;
    private String nombre;
    private String tipo;
    private String estado;
    private String tiempoLimite;
    private int proyectoId;
    private int personaId;

    public Tarea() {}

    public Tarea(int id, String nombre, String tipo, String estado, String tiempoLimite, int proyectoId, int personaId) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.estado = estado;
        this.tiempoLimite = tiempoLimite;
        this.proyectoId = proyectoId;
        this.personaId = personaId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getTiempoLimite() { return tiempoLimite; }
    public void setTiempoLimite(String tiempoLimite) { this.tiempoLimite = tiempoLimite; }

    public int getProyectoId() { return proyectoId; }
    public void setProyectoId(int proyectoId) { this.proyectoId = proyectoId; }

    public int getPersonaId() { return personaId; }
    public void setPersonaId(int personaId) { this.personaId = personaId; }
}