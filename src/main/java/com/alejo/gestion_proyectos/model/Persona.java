package com.alejo.gestion_proyectos.model;

public class Persona {
    private int id;
    private String nombre;
    private String email;
    private String cargo;

    public Persona() {
    }

    public Persona(int id, String nombre, String email, String cargo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.cargo = cargo;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

}
