package com.validacad.valida_email.api;

import com.validacad.valida_email.service.EmailValidationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/emails")
@Tag(name = "Validação de e-mail")
public class EmailValidationController {

    private final EmailValidationService emailValidationService;

    public EmailValidationController(EmailValidationService emailValidationService) {
        this.emailValidationService = emailValidationService;
    }

    @PostMapping("/validate")
    @Operation(
            summary = "Valida uma lista de endereços de e-mail",
            description = "Valida apenas a sintaxe. Não consulta DNS nem confirma a existência da caixa postal. "
                    + "Valores que não sejam texto, incluindo valores nulos ou em branco, são considerados inválidos.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Array JSON com os valores a validar.",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(
                                    description = "Valor JSON a validar; somente textos podem ser válidos."
                            )),
                            examples = @ExampleObject(value = "[\"ana@example.com\", \"nao-e-email\", 42, null]")
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Resultados da validação na mesma ordem dos valores recebidos.",
                            content = @Content(
                                    mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = EmailValidationResult.class))
                            )
                    ),
                    @ApiResponse(responseCode = "400", description = "O corpo da requisição não é um array JSON.")
            }
    )
    public List<EmailValidationResult> validate(@RequestBody List<Object> emails) {
        return emails.stream()
                .map(email -> new EmailValidationResult(email, emailValidationService.isValid(email)))
                .toList();
    }
}
