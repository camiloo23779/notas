package com.colegio.sistema_notas.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "profesores")
public class Profesor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_profesor")
    private Integer idProfesor;

    private String nombre;
    private String apellido;

    @Column(unique = true, nullable = false)
    private String email;

    private String especialidad;

    // Relación con asignaturas
    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Asignatura> asignaturas;
}
