package com.cic_admision.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;

@Data
@Entity
@Table(name = "admision_documentos")
public class AdmisionDocumentos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_doc_admision")
    private Long idDocAdmision;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_admision", nullable = false)
    private AdmisionRegistros admision;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_documento", nullable = false)
    private AdmisionTiposDocumento tipoDocumento;

    @Column(name = "nombre_archivo", nullable = false)
    private String nombreArchivo;

    @Column(name = "ruta_relativa", nullable = false, length = 512)
    private String rutaRelativa;

    @Column(name = "fecha_subida", updatable = false)
    private Instant fechaSubida;

    @PrePersist
    protected void onCreate() {
        this.fechaSubida = Instant.now();
    }
}
