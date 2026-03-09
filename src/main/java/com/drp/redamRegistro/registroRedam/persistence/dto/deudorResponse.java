package com.drp.redamRegistro.registroRedam.persistence.dto;

import lombok.Data;

@Data
public class deudorResponse {

    private Long id;
    private String tipoDocDeudor;
    private String docDeudor;
    private String nombresDeudor;
    private String apellidosDeudor;
}
