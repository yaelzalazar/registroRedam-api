package com.drp.redamRegistro.registroRedam.persistence.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Data
@Entity
@Table(name = "expediente")

public class expediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "deudor_id", nullable = false)
    private deudor deudor;

    @ManyToOne
    @JoinColumn(name = "tribunal_id", nullable = false)
    private tribunales tribunal;

    @Column(name = "numero_expediente", nullable = false)
    private String numeroExpediente;

    @OneToMany(mappedBy = "expediente")
    @JsonManagedReference
    private List<registroRedam> registros;
}
