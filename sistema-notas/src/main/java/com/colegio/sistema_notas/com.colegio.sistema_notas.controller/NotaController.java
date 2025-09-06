package com.colegio.sistema_notas.controller;

import com.colegio.sistema_notas.dao.NotaRepository;
import com.colegio.sistema_notas.model.Nota;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
public class NotaController {

    private final NotaRepository notaRepository;

    public NotaController(NotaRepository notaRepository) {
        this.notaRepository = notaRepository;
    }

    @GetMapping
    public List<Nota> listar() {
        return notaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Nota obtenerPorId(@PathVariable Integer id) {
        return notaRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Nota crear(@RequestBody Nota nota) {
        return notaRepository.save(nota);
    }

    @PutMapping("/{id}")
    public Nota actualizar(@PathVariable Integer id, @RequestBody Nota nota) {
        nota.setIdNota(id);
        return notaRepository.save(nota);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        notaRepository.deleteById(id);
    }
}
