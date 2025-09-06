package com.colegio.sistema_notas.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "asignaturas")
public class Asignatura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asignatura")
    private Integer idAsignatura;

    @Column(name = "nombre_asignatura", nullable = false)
    private String nombreAsignatura;

    // Relación con profesor
    @ManyToOne
    @JoinColumn(name = "id_profesor")
    private Profesor profesor;

    // Relación con inscripciones
    @OneToMany(mappedBy = "asignatura", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Inscripcion> inscripciones;
}
