package com.drp.redamRegistro.registroRedam.persistence.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tribunales")

public class tribunales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //relacion con provincias

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provincia_id", nullable = false)
    private provincias provincia;

    //datos del tribunal

    @Column(name = "tribunal")
    private String tribunal;

}
