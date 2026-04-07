package com.alejo.gestion_proyectos.dto;

public class PersonaResponseDTO {

    private int id;
    private String nombre;
    private String email;
    private String cargo;

    

    public PersonaResponseDTO() {
    }

    public PersonaResponseDTO(int id, String nombre, String email, String cargo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.cargo = cargo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getCargo() {
        return cargo;
    }
}
