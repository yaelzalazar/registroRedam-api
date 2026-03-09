package com.drp.redamRegistro.registroRedam.persistence.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Data
@Entity
@Table(name = "auditoria_modificado")

public class auditoriaModificado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "registro_redam_id")
    private registroRedam registroRedam;

    //@ManyToOne(optional = false)
    //@JoinColumn(name = "usuario_id")
    //private usuarios usuario;

    @Column(name = "campo_modificado")
    private String campoModificado;

    @Column(name = "valor_anterior")
    private String valorAnterior;

    @Column(name = "valor_nuevo")
    private String valorNuevo;

    @Column(name = "fecha_modificacion")
    private OffsetDateTime fechaModificacion;
}
