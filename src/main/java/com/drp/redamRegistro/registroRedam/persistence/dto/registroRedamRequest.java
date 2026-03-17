//Este es el json que le vamos a mandar en postman
package com.drp.redamRegistro.registroRedam.persistence.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data

//respuesta del json en el insert de forma ordenada:
@JsonPropertyOrder({
        "id",

        "provincia",
        "tribunal",
        "dniDeudor",
        "numeroExpediente",
        "motivo",
        "monto",
        "banco",
        "nombreDemandante",
        "apellidoDemandante",
        "tipoDocDemandante",
        "dniDemandante",
        "observaciones"
})


public class registroRedamRequest {

    @NotBlank(message = "La provincia es obligatoria")
    private String provincia;

    @NotBlank(message = "El tribunal es obligatorio")
    private String tribunal;

    // ================= DEUDOR =================

    @NotBlank(message = "El DNI del deudor es obligatorio")
    private String dniDeudor;

    @NotBlank(message = "El Nombre del deudor es obligatorio")
    private String nombreDeudor;

    @NotBlank(message = "El Apellido del deudor es obligatorio")
    private String apellidoDeudor;

    @NotBlank(message = "El tipo de documento del deudor es obligatorio")
    private String tipoDocDeudor;

    // ================= EXPEDIENTE =================

    @NotBlank(message = "El número de expediente es obligatorio")
    private String numeroExpediente;

    private Long id;
    private String motivo;
    private String monto;
    private String banco;

    // ================= DEMANDANTE =================
    @NotBlank(message = "El nombre del demandante es obligatorio")
    private String nombreDemandante;

    @NotBlank(message = "El apellido del demandante es obligatorio")
    private String apellidoDemandante;

    @NotBlank(message = "El tipo de documento del demandante es obligatorio")
    private String tipoDocDemandante;

    @NotBlank(message = "El DNI del demandante es obligatorio")
    private String dniDemandante;

    private String observaciones;

}
