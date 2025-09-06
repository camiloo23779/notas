package com.colegio.sistema_notas.controller;

import com.colegio.sistema_notas.dao.ProfesorRepository;
import com.colegio.sistema_notas.model.Profesor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    private final ProfesorRepository profesorRepository;

    public ProfesorController(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    @GetMapping
    public List<Profesor> listar() {
        return profesorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Profesor obtenerPorId(@PathVariable Integer id) {
        return profesorRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Profesor crear(@RequestBody Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    @PutMapping("/{id}")
    public Profesor actualizar(@PathVariable Integer id, @RequestBody Profesor profesor) {
        profesor.setIdProfesor(id);
        return profesorRepository.save(profesor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        profesorRepository.deleteById(id);
    }
}
