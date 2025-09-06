package com.colegio.sistema_notas.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "notas")
public class Nota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nota")
    private Integer idNota;

    @ManyToOne
    @JoinColumn(name = "id_inscripcion", nullable = false)
    private Inscripcion inscripcion;

    @Column(nullable = false)
    private Double nota;

    @Column(name = "tipo_evaluacion")
    private String tipoEvaluacion;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_evaluacion", nullable = false)
    private Date fechaEvaluacion;
}
