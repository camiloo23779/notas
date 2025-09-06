package com.colegio.sistema_notas.controller;

import com.colegio.sistema_notas.dao.InscripcionRepository;
import com.colegio.sistema_notas.model.Inscripcion;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionRepository inscripcionRepository;

    public InscripcionController(InscripcionRepository inscripcionRepository) {
        this.inscripcionRepository = inscripcionRepository;
    }

    @GetMapping
    public List<Inscripcion> listar() {
        return inscripcionRepository.findAll();
    }

    @GetMapping("/{id}")
    public Inscripcion obtenerPorId(@PathVariable Integer id) {
        return inscripcionRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Inscripcion crear(@RequestBody Inscripcion inscripcion) {
        return inscripcionRepository.save(inscripcion);
    }

    @PutMapping("/{id}")
    public Inscripcion actualizar(@PathVariable Integer id, @RequestBody Inscripcion inscripcion) {
        inscripcion.setIdInscripcion(id);
        return inscripcionRepository.save(inscripcion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        inscripcionRepository.deleteById(id);
    }
}
