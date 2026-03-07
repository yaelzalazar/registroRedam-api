//Esto activa validaciones automaticas
//Si falta un campo en GlobalExceptionHandler lo captura
package com.drp.redamRegistro.registroRedam.persistence.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class deudorRequest {
    @NotBlank(message = "El tipo de documento es obligatorio")
    private String tipoDocDeudor;

    @NotBlank(message = "El DNI es obligatorio")
    private String docDeudor;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombresDeudor;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellidosDeudor;
}
