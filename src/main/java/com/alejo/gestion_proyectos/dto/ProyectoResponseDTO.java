package com.alejo.gestion_proyectos.dto;

public class ProyectoResponseDTO {
    private int id;
    private String nombre;
    private String descripcion;

    public ProyectoResponseDTO() { /*devuelve lo que quiere ver el cliente */
    }

    public ProyectoResponseDTO(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}
