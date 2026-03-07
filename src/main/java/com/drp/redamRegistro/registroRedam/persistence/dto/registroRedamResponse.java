package com.drp.redamRegistro.registroRedam.persistence.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({
        "id",
        "provincia",
        "tribunal",
        "nombreDeudor",
        "apellidoDeudor",
        "tipoDocDeudor",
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
public class registroRedamResponse {

    private Long id;

    private String provincia;
    private String tribunal;

    private String nombreDeudor;
    private String apellidoDeudor;
    private String tipoDocDeudor;
    private String dniDeudor;

    private String numeroExpediente;
    private String motivo;
    private String monto;
    private String banco;

    private String nombreDemandante;
    private String apellidoDemandante;
    private String tipoDocDemandante;
    private String dniDemandante;

    private String observaciones;
}
