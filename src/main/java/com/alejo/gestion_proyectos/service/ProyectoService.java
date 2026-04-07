package com.alejo.gestion_proyectos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alejo.gestion_proyectos.dto.ProyectoRequestDTO;
import com.alejo.gestion_proyectos.dto.ProyectoResponseDTO;
import com.alejo.gestion_proyectos.model.Proyecto;
import com.alejo.gestion_proyectos.repository.ProyectoRepository;

@Service
public class ProyectoService {
    private final ProyectoRepository repo;

    public ProyectoService(ProyectoRepository repo) {
        this.repo = repo;
    }

    public void crear(ProyectoRequestDTO dto) {
        Proyecto p = new Proyecto();
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setFechaInicio(dto.getFechaInicio()); 
        p.setEstado(dto.getEstado());           
        repo.crear(p);
    }

    public List<ProyectoResponseDTO> listar() {
        return repo.listarTodos().stream()
                .map(p -> new ProyectoResponseDTO(
                        p.getId(),
                        p.getNombre(),
                        p.getDescripcion()))
                .toList();
    }

    public void actualizar(int id, ProyectoRequestDTO dto) {
        Proyecto p = new Proyecto();
        p.setId(id);
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setFechaInicio(dto.getFechaInicio()); 
        p.setEstado(dto.getEstado());           
        repo.actualizar(p);
    }

    public void eliminar(int id) {
        repo.eliminar(id);
    }
}
