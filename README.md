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

* **controller.ApiExceptionHandler**  
  Handler global para tratamento de erros de validação

---

## Endpoints disponíveis

### Criar lançamento

**POST** `/transactions`

Payload (DTO de entrada):

```json
{
  "type": "EXPENSE",
  "description": "Nubank",
  "amount": 1354.27
}
```

Resposta (DTO de saída):

```json
{
  "id": "a3c9b8b2-9e2f-4c33-9f2b-0a5a8c7b1c12",
  "type": "EXPENSE",
  "description": "Nubank",
  "amount": 1354.27
}
```

Validações aplicadas:
* `type` obrigatório
* `description` obrigatório e não vazio
* `amount` obrigatório e maior que zero

---

### Listar lançamentos

**GET** `/transactions`

---

### Atualizar lançamento por ID

**PUT** `/transactions/{id}`

Exemplo de payload:

```json
{
  "type": "EXPENSE",
  "description": "Nubank (ajustado)",
  "amount": 1500.00
}
```

---

### Excluir lançamento por ID

**DELETE** `/transactions/{id}`

Exemplo:

```
DELETE /transactions/0a5912a4-efc5-4748-a63f-72a615b6d4d0
```

---

### Resumo financeiro

**GET** `/summary`

Resposta:

```json
{
  "totalIncome": 5000,
  "totalExpense": 1354.27,
  "balance": 3645.73
}
```

---

### Health check

**GET** `/health`

Endpoint simples para verificação de disponibilidade da aplicação.

---

## Validação de entrada e tratamento de erros

A API utiliza **Bean Validation** para garantir a consistência dos dados enviados.

Quando o payload é inválido, a API retorna **HTTP 400 (Bad Request)** com um JSON padronizado contendo os campos inválidos e suas respectivas mensagens.

Exemplo de payload inválido:

```json
{
  "type": "EXPENSE",
  "description": "",
  "amount": -1
}
```

Resposta:

```json
{
  "status": 400,
  "error": "Validation failed",
  "fields": {
    "description": "não deve estar em branco",
    "amount": "deve ser maior que 0",
    "type": "não deve ser nulo"
  }
}
```

---


## Testes automatizados

O projeto conta com **testes automatizados de integração** para os principais endpoints da API, utilizando:

* **JUnit 5**
* **Spring Boot Test**
* **MockMvc**

Os testes cobrem:
* Criação de lançamentos válidos (`POST /transactions`)
* Validação e rejeição de payloads inválidos (HTTP 400)
* Cálculo correto do resumo financeiro (`GET /summary`)
* Integração entre camada de controller e service

Para executar os testes:

```bash
./mvnw test
```
No Windows:
```bash
mvnw.cmd test
```
---
## Documentação (Swagger)

Com a aplicação em execução, a documentação interativa pode ser acessada em:

```
http://localhost:8080/swagger-ui/index.html
```

---

## Como executar o projeto

### Pré-requisitos

* Java 17 ou superior
* Git

### Executar localmente

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
mvnw.cmd spring-boot:run
```

---

## Tecnologias utilizadas

* Java 17
* Spring Boot
* Spring Web
* Bean Validation (`spring-boot-starter-validation`)
* Swagger / OpenAPI (`springdoc-openapi`)
* Maven
* Git / GitHub

---

## Observações

* Os dados são armazenados **em memória** (sem banco de dados nesta versão).
* O projeto é evoluído de forma incremental, com commits pequenos e bem definidos.
* O foco principal é aprendizado prático e construção de um portfólio sólido em backend Java.

---

## Próximos passos planejados

* Aplicar DTOs de saída também nos endpoints de listagem e atualização
* Tratamento de erros de recurso não encontrado (HTTP 404)
* Criação de **camada de testes automatizados** (JUnit e MockMvc)
* Persistência com banco de dados (JPA)
* Paginação e ordenação de resultados

---


## Persistência de dados

A aplicação passou a utilizar **persistência real de dados**, implementada com **Spring Data JPA** e banco **H2 em memória**, mantendo **zero fricção** para desenvolvimento local e testes automatizados.

A mudança foi realizada de forma **transparente**, sem alteração nos endpoints ou no contrato da API.

### Características da persistência

* Persistência implementada com **Spring Data JPA**
* Banco **H2 em memória** (ativo apenas enquanto a aplicação está em execução)
* IDs gerados automaticamente pelo banco (`Long`)
* Mapeamento JPA utilizando:
  * `@Entity`
  * `@Id` + `@GeneratedValue`
  * `@Enumerated(EnumType.STRING)`
* Regras de negócio preservadas na camada de service
* Testes de integração continuam passando, sem uso de mocks de repositório

### Console do H2

Com a aplicação em execução, o console do H2 pode ser acessado em:


---

## Persistência de dados

A aplicação passou a utilizar **persistência real de dados**, implementada com **Spring Data JPA** e banco **H2 em memória**, mantendo **zero fricção** para desenvolvimento local e testes automatizados.

A mudança foi realizada de forma **transparente**, sem alteração nos endpoints ou no contrato da API.

### Características da persistência

* Persistência implementada com **Spring Data JPA**
* Banco **H2 em memória** (ativo apenas enquanto a aplicação está em execução)
* IDs gerados automaticamente pelo banco (`Long`)
* Mapeamento JPA utilizando:
  * `@Entity`
  * `@Id` + `@GeneratedValue`
  * `@Enumerated(EnumType.STRING)`
* Regras de negócio preservadas na camada de service
* Testes de integração continuam passando, sem uso de mocks de repositório

### Console do H2

Com a aplicação em execução, o console do H2 pode ser acessado em:

```bash
http://localhost:8080/h2-console
```

Configuração padrão:
* JDBC URL: `jdbc:h2:mem:smartflow-db`
* User: `sa`
* Password: *(vazio)*

---

## Arquitetura (atualização)

O projeto passou a incluir a camada:

* **repository**  
  Interfaces de acesso a dados utilizando **Spring Data JPA**

---

## Tecnologias utilizadas (atualização)

Adicionar à lista:

* Spring Data JPA
* H2 Database (em memória)

---

## Observações (atualização)

* Os dados são armazenados em **banco H2 em memória**, utilizando **Spring Data JPA**, com foco em desenvolvimento e testes locais.

---
---

## Persistência de dados

A aplicação passou a utilizar **persistência real de dados**, implementada com **Spring Data JPA** e banco **H2 em memória**, mantendo **zero fricção** para desenvolvimento local e testes automatizados.

A mudança foi realizada de forma **transparente**, sem alteração nos endpoints ou no contrato da API.

### Características da persistência

* Persistência implementada com **Spring Data JPA**
* Banco **H2 em memória** (ativo apenas enquanto a aplicação está em execução)
* IDs gerados automaticamente pelo banco (`Long`)
* Mapeamento JPA utilizando:
  * `@Entity`
  * `@Id` + `@GeneratedValue`
  * `@Enumerated(EnumType.STRING)`
* Regras de negócio preservadas na camada de service
* Testes de integração continuam passando, sem uso de mocks de repositório

### Console do H2

Com a aplicação em execução, o console do H2 pode ser acessado em:

http://localhost:8080/h2-console


Configuração padrão:
* JDBC URL: `jdbc:h2:mem:smartflow-db`
* User: `sa`
* Password: *(vazio)*

---

## Execução com Docker

O projeto pode ser executado via **Docker**, permitindo ambiente consistente e facilitando o deploy em servidores (VPS).

### Build da imagem

Na raiz do projeto:

```bash
docker build -t smartflow:local .
```

## Próximos passos planejados (atualização)

* Migração para **PostgreSQL**
* Versionamento de schema com **Flyway**
* Separação de perfis (`dev`, `test`, `prod`)
* Paginação e ordenação com Spring Data
* Queries agregadas com JPA


