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
            "observaciones",
            "alta"
    })
    public static class contenidoDetalle {

        private int registro;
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
        private String alta;
    }
}
