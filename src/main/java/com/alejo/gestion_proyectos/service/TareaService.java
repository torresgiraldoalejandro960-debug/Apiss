package com.alejo.gestion_proyectos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alejo.gestion_proyectos.dto.TareaRequestDTO;
import com.alejo.gestion_proyectos.dto.TareaResponseDTO;
import com.alejo.gestion_proyectos.model.Tarea;
import com.alejo.gestion_proyectos.repository.TareaRepository;

@Service
public class TareaService {

    private final TareaRepository repo;

    public TareaService(TareaRepository repo) {
        this.repo = repo;
    }

    public void crear(TareaRequestDTO dto) {
        Tarea t = new Tarea();
        t.setNombre(dto.getNombre());
        t.setTipo(dto.getTipo());
        t.setEstado(dto.getEstado());
        t.setTiempoLimite(dto.getTiempoLimite());
        t.setProyectoId(dto.getProyectoId());
        t.setPersonaId(dto.getPersonaId());
        repo.crear(t);
    }

    public List<TareaResponseDTO> listar() {
        return repo.listarTodos().stream()
                .map(t -> new TareaResponseDTO(
                        t.getId(),
                        t.getNombre(),
                        t.getTipo(),
                        t.getEstado(),
                        t.getTiempoLimite(),
                        t.getProyectoId(),
                        t.getPersonaId()))
                .toList();
    }

    public void actualizar(int id, TareaRequestDTO dto) {
        Tarea t = new Tarea();
        t.setId(id);
        t.setNombre(dto.getNombre());
        t.setTipo(dto.getTipo());
        t.setEstado(dto.getEstado());
        t.setTiempoLimite(dto.getTiempoLimite());
        t.setProyectoId(dto.getProyectoId());
        t.setPersonaId(dto.getPersonaId());
        repo.actualizar(t);
    }

    public void eliminar(int id) {
        repo.eliminar(id);
    }
}