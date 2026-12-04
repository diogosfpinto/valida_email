package com.validacad.valida_email.api;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Resultado da validação sintática de um valor recebido.")
public record EmailValidationResult(
        @Schema(description = "Valor original recebido na requisição.")
        Object email,
        @Schema(description = "Indica se o valor é texto e possui formato de e-mail válido.")
        boolean valid
) {
}
