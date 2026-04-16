package com.cic_admision.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "admision_tipos_documento")
public class AdmisionTiposDocumento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "es_obligatorio")
    private Boolean esObligatorio = true;

    private Boolean activo = true;
}
