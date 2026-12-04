package com.validacad.valida_email;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "Valida E-mail API",
        version = "1.0.0",
        description = "API REST para validar a sintaxe de endereços de e-mail."
))
public class ValidaEmailApplication {

    public static void main(String[] args) {
        SpringApplication.run(ValidaEmailApplication.class, args);
    }

}
