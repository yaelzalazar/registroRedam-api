package com.drp.redamRegistro.registroRedam.persistence.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@Data
@JsonPropertyOrder({
        "flag",
        "fechaHoraConsulta",
        "status",
        "error",
        "mensaje"
})
public class errorResponse {

    private boolean flag;
    private String fechaHoraConsulta;
    private int status;
    private String error;
    private String mensaje;
}
