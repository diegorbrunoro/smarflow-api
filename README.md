# Smartflow API

API REST para controle de lançamentos financeiros (**receitas e despesas**), desenvolvida em **Java 17** com **Spring Boot**, com documentação automática via **Swagger (OpenAPI)**.

Este projeto foi criado com foco em **aprendizado prático de backend**, seguindo boas práticas iniciais como organização em camadas, validação de entrada, tratamento de erros e evolução incremental para **portfólio profissional**.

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
* Uso de **DTO no POST** para desacoplar contrato da API do modelo interno
* Documentação interativa com Swagger

---

## Arquitetura

O projeto segue uma organização simples e didática em camadas:

* **controller**  
  Camada responsável pelos endpoints REST e contratos da API (DTOs)

* **service**  
  Contém a lógica de negócio e manipulação dos dados

* **model**  
  Entidades de domínio e enums

* **controller.dto**  
  Objetos de transferência de dados (DTOs) usados como contrato da API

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
* O projeto está sendo desenvolvido de forma incremental, com commits pequenos e bem definidos.
* O foco principal é aprendizado prático e construção de um portfólio sólido em backend Java.

---

## Próximos passos planejados

* Introdução de DTOs também para response
* Tratamento de erros de recurso não encontrado (HTTP 404)
* Persistência com banco de dados (JPA)
* Paginação e ordenação de resultados
* Testes automatizados (JUnit / MockMvc)

---

### Próximo passo imediato (desenvolvimento)

👉 Introduzir **DTO de saída (`TransactionResponse`)**, completando a separação entre contrato da API e modelo de domínio.
