package com.drp.redamRegistro.registroRedam.persistence.dto;

import lombok.Data;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@Data
@JsonPropertyOrder({
        "flag",
        "esDeudor",
        "fechaHoraConsulta",
        "contenido"
})
public class deudorDetalleResponse {

    private boolean flag;
    private String esDeudor;
    private String fechaHoraConsulta;
    private List<contenidoDetalle> contenido;

    @Data
    @JsonPropertyOrder({
            "registro",
            "tribunal",
            "dni",
            "deudor",
            "provincia",
            "alta"
    })
    public static class contenidoDetalle {
        private int registro;
        private String tribunal;
        private String dni;
        private String deudor;
        private String provincia;
        private String alta;
    }
}
