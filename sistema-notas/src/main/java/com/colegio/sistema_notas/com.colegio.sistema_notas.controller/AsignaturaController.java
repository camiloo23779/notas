package com.colegio.sistema_notas.controller;

import com.colegio.sistema_notas.dao.AsignaturaRepository;
import com.colegio.sistema_notas.model.Asignatura;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asignaturas")
public class AsignaturaController {

    private final AsignaturaRepository asignaturaRepository;

    public AsignaturaController(AsignaturaRepository asignaturaRepository) {
        this.asignaturaRepository = asignaturaRepository;
    }

    @GetMapping
    public List<Asignatura> listar() {
        return asignaturaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Asignatura obtenerPorId(@PathVariable Integer id) {
        return asignaturaRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Asignatura crear(@RequestBody Asignatura asignatura) {
        return asignaturaRepository.save(asignatura);
    }

    @PutMapping("/{id}")
    public Asignatura actualizar(@PathVariable Integer id, @RequestBody Asignatura asignatura) {
        asignatura.setIdAsignatura(id);
        return asignaturaRepository.save(asignatura);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        asignaturaRepository.deleteById(id);
    }
}
