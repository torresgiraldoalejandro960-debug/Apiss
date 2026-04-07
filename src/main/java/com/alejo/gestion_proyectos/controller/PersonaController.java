package com.alejo.gestion_proyectos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alejo.gestion_proyectos.dto.PersonaRequestDTO;
import com.alejo.gestion_proyectos.dto.PersonaResponseDTO;
import com.alejo.gestion_proyectos.service.PersonaService;

@RestController
@RequestMapping("/personas")
public class PersonaController {

    private final PersonaService service;

    public PersonaController(PersonaService service) {
        this.service = service;
    }

    @GetMapping
    public List<PersonaResponseDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public String crear(@RequestBody PersonaRequestDTO dto) {
        service.crear(dto);
        return "PERSONA CREADA EXITOSAMENTE";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable int id, @RequestBody PersonaRequestDTO dto) {
        service.actualizar(id, dto);
        return "PERSONA ACTUALIZADA EXITOSAMENTE";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        service.eliminar(id);
        return "PERSONA ELIMINADA EXITOSAMENTE";
    }
}