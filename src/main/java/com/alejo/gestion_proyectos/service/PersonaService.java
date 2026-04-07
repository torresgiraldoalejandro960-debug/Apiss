package com.alejo.gestion_proyectos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alejo.gestion_proyectos.dto.PersonaRequestDTO;
import com.alejo.gestion_proyectos.dto.PersonaResponseDTO;
import com.alejo.gestion_proyectos.model.Persona;
import com.alejo.gestion_proyectos.repository.PersonaRepository;

@Service
public class PersonaService {

    private final PersonaRepository repo;

    public PersonaService(PersonaRepository repo) {
        this.repo = repo;
    }

    public void crear(PersonaRequestDTO dto) {
        Persona p = new Persona();
        p.setNombre(dto.getNombre());
        p.setEmail(dto.getEmail());
        p.setCargo(dto.getCargo());
        repo.crear(p);
    }

    public List<PersonaResponseDTO> listar() {
        return repo.listarTodos().stream()
                .map(p -> new PersonaResponseDTO(
                        p.getId(),
                        p.getNombre(),
                        p.getEmail(),
                        p.getCargo()))
                .toList();
    }

    public void actualizar(int id, PersonaRequestDTO dto) {
        Persona p = new Persona();
        p.setId(id);
        p.setNombre(dto.getNombre());
        p.setEmail(dto.getEmail());
        p.setCargo(dto.getCargo());
        repo.actualizar(p);
    }

    public void eliminar(int id) {
        repo.eliminar(id);
    }
}