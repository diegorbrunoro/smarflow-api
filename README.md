# Smartflow API

API REST para controle de lançamentos financeiros (receitas e despesas), desenvolvida em Java 17 com Spring Boot, com documentação automática via Swagger (OpenAPI).

Este projeto foi criado com foco em aprendizado prático de backend Java, aplicando boas práticas como organização em camadas, persistência real, validação de entrada, tratamento de erros, uso de DTOs e evolução incremental para portfólio profissional.

---

## Funcionalidades atuais

- Cadastro de lançamentos financeiros (receita/despesa)
- Listagem de todos os lançamentos
- Atualização de lançamentos por ID
- Exclusão de lançamentos por ID
- Geração de resumo financeiro:
  - Total de receitas
  - Total de despesas
  - Saldo
- Validação de entrada com Bean Validation
- Tratamento global de erros de validação (HTTP 400 padronizado)
- Uso de DTOs de entrada e saída
- Persistência real com banco relacional
- Documentação interativa com Swagger

---

## Arquitetura

O projeto segue uma organização simples e didática em camadas:

- controller
  Endpoints REST e orquestração das requisições

- controller.dto
  DTOs de entrada e saída (contrato da API desacoplado do modelo)

- service
  Regras de negócio e validações de domínio

- model
  Entidades JPA e enums da aplicação

- repository
  Camada de acesso a dados com Spring Data JPA

- config
  Configurações globais (ex.: CORS)

- controller.ApiExceptionHandler
  Tratamento global de erros de validação

---

## Endpoints disponíveis

### Criar lançamento

POST /transactions

Payload (DTO de entrada) - exemplo:
{
"type": "EXPENSE",
"description": "Nubank",
"amount": 1354.27
}

Resposta (DTO de saída) - exemplo:
{
"id": 1,
"type": "EXPENSE",
"description": "Nubank",
"amount": 1354.27
}

Validações aplicadas:
- type obrigatório
- description obrigatório e não vazio
- amount obrigatório e maior que zero

---

### Listar lançamentos

GET /transactions

---

### Atualizar lançamento por ID

PUT /transactions/{id}

Payload - exemplo:
{
"type": "EXPENSE",
"description": "Nubank (ajustado)",
"amount": 1500.00
}

---

### Excluir lançamento por ID

DELETE /transactions/{id}

---

### Resumo financeiro

GET /summary

Resposta - exemplo:
{
"totalIncome": 5000,
"totalExpense": 1354.27,
"balance": 3645.73
}

---

## Validação de entrada e tratamento de erros

A API utiliza Bean Validation para garantir consistência dos dados.

Quando o payload é inválido, a API retorna HTTP 400 com um JSON padronizado.

Exemplo de payload inválido:
{
"type": "EXPENSE",
"description": "",
"amount": -1
}

Resposta - exemplo:
{
"status": 400,
"error": "Validation failed",
"fields": {
"description": "não deve estar em branco",
"amount": "deve ser maior que 0",
"type": "não deve ser nulo"
}
}

---

## Persistência de dados

A aplicação utiliza persistência real com banco relacional, baseada em Spring Data JPA.

### Ambientes e perfis

- default (application.properties)
  Banco H2 em memória
  Usado para testes automatizados e simplicidade local

- dev (application-dev.yml)
  Banco PostgreSQL, executado via Docker Compose

A troca de banco ocorre sem alteração nos endpoints ou no contrato da API, apenas por configuração de perfil.

### Características

- Spring Data JPA
- PostgreSQL 16 (dev)
- H2 em memória (test / default)
- IDs gerados automaticamente
- Enum persistido como VARCHAR
- Regras de negócio na camada de service

---

## Banco de dados (PostgreSQL via Docker)

Subir o banco PostgreSQL:
docker compose up -d

Conectar ao banco:
docker exec -it smartflow-postgres psql -U smartflow -d smartflow

---

## Execução da aplicação

### Local (perfil dev)

Linux/macOS:
SPRING_PROFILES_ACTIVE=dev ./mvnw spring-boot:run

Windows (PowerShell):
$env:SPRING_PROFILES_ACTIVE="dev"; .\mvnw spring-boot:run

---

## Testes automatizados

Testes de integração com:
- JUnit 5
- Spring Boot Test
- MockMvc

Cobertura:
- POST /transactions
- Validações (HTTP 400)
- GET /summary
- Integração controller → service → repository

Executar:
./mvnw test

No Windows:
mvnw.cmd test

---

## Docker (aplicação)

Build da imagem:
docker build -t smartflow:local .

Executar:
docker run -p 8080:8080 smartflow:local

---

## Documentação (Swagger)

Disponível em:
http://localhost:8080/swagger-ui/index.html

---

## Tecnologias utilizadas

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Bean Validation
- PostgreSQL
- H2 Database
- Swagger / OpenAPI
- Maven
- Docker / Docker Compose
- Git / GitHub

---

## Observações

- Persistência real já implementada
- Separação por perfis
- Código evoluído de forma incremental
- Commits pequenos e objetivos


---

## Próximos passos planejados

- Versionamento de schema com Flyway
- Tratamento de erros HTTP 404
- Paginação e ordenação
- Spring Security + JWT
- Actuator (health, metrics)
- CI/CD (GitHub Actions)
- Consumo da API por frontend web e mobile
