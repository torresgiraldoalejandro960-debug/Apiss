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

import com.alejo.gestion_proyectos.dto.TareaRequestDTO;
import com.alejo.gestion_proyectos.dto.TareaResponseDTO;
import com.alejo.gestion_proyectos.service.TareaService;

@RestController
@RequestMapping("/tareas")
public class TareaController {

    private final TareaService service;

    public TareaController(TareaService service) {
        this.service = service;
    }

    @GetMapping
    public List<TareaResponseDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public String crear(@RequestBody TareaRequestDTO dto) {
        service.crear(dto);
        return "TAREA CREADA EXITOSAMENTE";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable int id, @RequestBody TareaRequestDTO dto) {
        service.actualizar(id, dto);
        return "TAREA ACTUALIZADA EXITOSAMENTE";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        service.eliminar(id);
        return "TAREA ELIMINADA EXITOSAMENTE";
    }
}