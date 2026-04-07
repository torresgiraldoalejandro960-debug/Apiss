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

import com.alejo.gestion_proyectos.dto.ProyectoRequestDTO;
import com.alejo.gestion_proyectos.dto.ProyectoResponseDTO;
import com.alejo.gestion_proyectos.service.ProyectoService;

@RestController
@RequestMapping("/proyectos")
public class ProyectoController {

    private final ProyectoService service;

    public ProyectoController(ProyectoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProyectoResponseDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public String crear(@RequestBody ProyectoRequestDTO dto) {
        service.crear(dto);
        return "PROYECTO CREADO EXITAMENTE";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable int id, @RequestBody ProyectoRequestDTO dto) {
        service.actualizar(id, dto);
        return "PROYECTO ACTUALIZADO EXITOSAMENTE";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        service.eliminar(id);
        return "PROYECTO ELIMINADO EXITOSAMENTE";
    }
}