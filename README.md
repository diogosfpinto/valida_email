# Valida E-mail

API REST para validar a sintaxe de uma lista de endereços de e-mail.

## Validar e-mails

Envie um `POST` para `/api/emails/validate` com um array JSON. A API retorna um array de resultados na mesma ordem, preservando o valor recebido no campo `email` e indicando a validade sintática em `valid`.

```http
POST /api/emails/validate
Content-Type: application/json
```

```json
["ana@example.com", "nao-e-email", 42]
```

```json
[
  {"email": "ana@example.com", "valid": true},
  {"email": "nao-e-email", "valid": false},
  {"email": 42, "valid": false}
]
```

A validação verifica apenas o formato; não consulta DNS nem confirma a existência da caixa postal. Itens que não sejam texto são retornados como inválidos. Um corpo que não seja um array JSON recebe HTTP `400 Bad Request`.

## Documentação OpenAPI

Com a aplicação em execução, a interface Swagger UI está disponível em [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html). A especificação OpenAPI em JSON pode ser consultada em [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs).
