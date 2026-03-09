package com.drp.redamRegistro.registroRedam.persistence.entities;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

//Para mostrar el mismo orden el json que el insert
@JsonPropertyOrder({
        "id",
        "tribunalId",
        "nombre",
        "apellido",
        "email",
        "rol",
        "autorizado"
})

@Entity
@Table(name = "usuarios")
@Getter
@Setter
public class usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tribunal_id", nullable = false)
    private Integer tribunalId;

    private String nombre;
    private String apellido;
    private String email;
    private String password;
    private String rol;
    private Boolean autorizado;
}


