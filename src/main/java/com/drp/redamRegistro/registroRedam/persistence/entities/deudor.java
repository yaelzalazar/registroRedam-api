package com.drp.redamRegistro.registroRedam.persistence.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Data
@Entity
@Table(name = "deudor")
public class deudor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_doc_deudor", nullable = false)
    private String tipoDocDeudor;

    @Column(name = "doc_deudor", nullable = false)
    private String docDeudor;

    @Column(name = "nombres_deudor", nullable = false)
    private String nombresDeudor;

    @Column(name = "apellidos_deudor", nullable = false)
    private String apellidosDeudor;

    @OneToMany(mappedBy = "deudor")
    @JsonManagedReference
    private List<expediente> expedientes;
}