# Smartflow API

API REST para controle de lançamentos financeiros (**receitas e despesas**), desenvolvida em **Java 17** com **Spring Boot**, com documentação automática via **Swagger (OpenAPI)**.

Este projeto foi criado com foco em **aprendizado prático de backend**, aplicando boas práticas iniciais como organização em camadas, validação de entrada, tratamento de erros, uso de DTOs e evolução incremental para **portfólio profissional**.

---

## Funcionalidades atuais

* Cadastro de lançamentos financeiros (receita/despesa)
* Listagem de todos os lançamentos
* Atualização de lançamentos por ID
* Exclusão de lançamentos por ID
* Geração de resumo financeiro:
  * Total de receitas
  * Total de despesas
  * Saldo
* Validação de entrada com **Bean Validation**
* Tratamento global de erros de validação (HTTP 400 padronizado)
* Uso de **DTOs de entrada e saída** para desacoplar o contrato da API do modelo interno
* Documentação interativa com Swagger

---

## Arquitetura

O projeto segue uma organização simples e didática em camadas:

* **controller**  
  Responsável pelos endpoints REST e orquestração das requisições

* **controller.dto**  
  Objetos de transferência de dados (DTOs) que definem o contrato de entrada e saída da API

* **service**  
  Contém a lógica de negócio e regras de processamento

* **model**  
  Entidades de domínio e enums internos da aplicação

* **repository**  
  Camada de acesso a dados utilizando **Spring Data JPA**

* **controller.ApiExceptionHandler**  
  Handler global para tratamento de erros de validação

---

## Endpoints disponíveis

### Criar lançamento

POST `/transactions`

Payload (DTO de entrada):

{
"type": "EXPENSE",
"description": "Nubank",
"amount": 1354.27
}

Resposta (DTO de saída):

{
"id": 1,
"type": "EXPENSE",
"description": "Nubank",
"amount": 1354.27
}

Validações aplicadas:
* type obrigatório
* description obrigatório e não vazio
* amount obrigatório e maior que zero

---

### Listar lançamentos

GET `/transactions`

---

### Atualizar lançamento por ID

PUT `/transactions/{id}`

Exemplo de payload:

{
"type": "EXPENSE",
"description": "Nubank (ajustado)",
"amount": 1500.00
}

---

### Excluir lançamento por ID

DELETE `/transactions/{id}`

Exemplo:

DELETE /transactions/1

---

### Resumo financeiro

GET `/summary`

Resposta:

{
"totalIncome": 5000,
"totalExpense": 1354.27,
"balance": 3645.73
}

---

### Health check

GET `/health`

Endpoint simples para verificação de disponibilidade da aplicação.

---

## Validação de entrada e tratamento de erros

A API utiliza **Bean Validation** para garantir a consistência dos dados enviados.

Quando o payload é inválido, a API retorna **HTTP 400 (Bad Request)** com um JSON padronizado contendo os campos inválidos e suas respectivas mensagens.

Exemplo de payload inválido:

{
"type": "EXPENSE",
"description": "",
"amount": -1
}

Resposta:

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

## Testes automatizados

O projeto conta com **testes automatizados de integração** para os principais endpoints da API, utilizando:

* JUnit 5
* Spring Boot Test
* MockMvc

Os testes cobrem:
* Criação de lançamentos válidos (POST /transactions)
* Validação e rejeição de payloads inválidos (HTTP 400)
* Cálculo correto do resumo financeiro (GET /summary)
* Integração entre camada de controller e service
* Persistência real com banco em memória

Para executar os testes:

./mvnw test

No Windows:

mvnw.cmd test

---

## Persistência de dados

A aplicação utiliza **persistência real de dados**, implementada com **Spring Data JPA** e banco **H2 em memória**, mantendo **zero fricção** para desenvolvimento local e testes automatizados.

A mudança foi realizada de forma **transparente**, sem alteração nos endpoints ou no contrato da API.

### Características da persistência

* Spring Data JPA
* Banco H2 em memória (ativo apenas durante a execução)
* IDs gerados automaticamente pelo banco (Long)
* Mapeamento JPA com:
  * @Entity
  * @Id + @GeneratedValue
  * @Enumerated(EnumType.STRING)
* Regras de negócio mantidas na camada de service
* Testes de integração sem uso de mocks de repositório

### Console do H2

Com a aplicação em execução, o console do H2 pode ser acessado em:

http://localhost:8080/h2-console

Configuração padrão:
* JDBC URL: jdbc:h2:mem:smartflow-db
* User: sa
* Password: (vazio)

---

## Execução com Docker

O projeto pode ser executado via Docker, sem necessidade de Java instalado localmente.

Build da imagem:

docker build -t smartflow:local .

Executar o container:

docker run --name smartflow -p 8080:8080 smartflow:local

---

## Documentação (Swagger)

Com a aplicação em execução, a documentação interativa pode ser acessada em:

http://localhost:8080/swagger-ui/index.html

---

## Tecnologias utilizadas

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* Bean Validation
* H2 Database
* Swagger / OpenAPI
* Maven
* Docker
* Git / GitHub

---

## Observações

* O banco H2 é volátil (dados são perdidos ao reiniciar a aplicação)
* O projeto é evoluído de forma incremental, com commits pequenos e bem definidos
* Foco em aprendizado prático e construção de portfólio backend Java

---

## Próximos passos planejados

* Migração para PostgreSQL
* Versionamento de schema com Flyway
* Separação de perfis (dev, test, prod)
* Paginação e ordenação com Spring Data
* Tratamento de erros HTTP 404
* Autenticação e autorização (JWT)
* Consumo da API por frontend web e aplicativo mobile
