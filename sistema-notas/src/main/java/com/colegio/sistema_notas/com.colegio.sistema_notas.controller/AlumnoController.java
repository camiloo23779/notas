package com.colegio.sistema_notas.controller;

import com.colegio.sistema_notas.dao.AlumnoRepository;
import com.colegio.sistema_notas.model.Alumno;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    private final AlumnoRepository alumnoRepository;

    public AlumnoController(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    @GetMapping
    public List<Alumno> listar() {
        return alumnoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Alumno obtenerPorId(@PathVariable Integer id) {
        return alumnoRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Alumno crear(@RequestBody Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    @PutMapping("/{id}")
    public Alumno actualizar(@PathVariable Integer id, @RequestBody Alumno alumno) {
        alumno.setIdAlumno(id);
        return alumnoRepository.save(alumno);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        alumnoRepository.deleteById(id);
    }
}
