package com.drp.redamRegistro.registroRedam.persistence.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "provincias")

public class provincias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // PK
    private Long id;

    @Column(name = "provincia")
    private String provincia; // nombre de la provincia

}
