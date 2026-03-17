package com.drp.redamRegistro.registroRedam.persistence.entities;

import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.time.OffsetDateTime;

@Data
@Entity
@Table(name = "registro_redam")
public class registroRedam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provincia_id", nullable = false)
    private provincias provincia;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "expediente_id", nullable = false)
    @JsonBackReference
    private expediente expediente;

    @Column(name = "motivo")
    private String motivo;

    @Column(name = "monto")
    private String monto;

    @Column(name = "banco")
    private String banco;

    @CreationTimestamp
    @Column(name = "fecha_alta_deudor", updatable = false)
    private OffsetDateTime fechaAltaDeudor;

    @Column(name = "fecha_baja_deudor")
    private OffsetDateTime fechaBajaDeudor;

    @Column(name = "nombres_demandante")
    private String nombreDemandante;

    @Column(name = "apellidos_demandante")
    private String apellidoDemandante;

    @Column(name = "tipo_doc_demandante")
    private String tipoDocDemandante;

    @Column(name = "doc_demandante")
    private String dniDemandante;

    @Column(name = "observaciones")
    private String observaciones;

    @Column(name = "eliminado")
    private String eliminado;
}
