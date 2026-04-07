package com.alejo.gestion_proyectos.dto;

public class TareaResponseDTO {

    private int id;
    private String nombre;
    private String tipo;
    private String estado;
    private String tiempoLimite;
    private int proyectoId;
    private int personaId;
    

    public TareaResponseDTO() {
    }

    public TareaResponseDTO(int id, String nombre, String tipo, String estado,
            String tiempoLimite, int proyectoId, int personaId) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;                   /* El ResponseDTO tiene constructor con todos los campos incluyendo id porque cuando devolvemos una tarea ya existe en la BD y el cliente necesita ver el id. El RequestDTO no tiene id por la misma razón de antes — MySQL lo genera solo. */
        this.estado = estado;
        this.tiempoLimite = tiempoLimite;
        this.proyectoId = proyectoId;
        this.personaId = personaId;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    public String getTiempoLimite() {
        return tiempoLimite;
    }

    public int getProyectoId() {
        return proyectoId;
    }

    public int getPersonaId() {
        return personaId;
    }
}
