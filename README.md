# Smartflow API

API REST para controle de lançamentos financeiros (**receitas e despesas**), desenvolvida em **Java 17** com **Spring Boot**, com documentação automática via **Swagger (OpenAPI)**.

Projeto criado com foco em **aprendizado prático de backend**, organização em camadas e **evolução incremental para portfólio**.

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
* Documentação interativa com Swagger

---

## Endpoints disponíveis

### Criar lançamento

**POST** `/transactions`

Exemplo de payload:

```json
{
  "type": "EXPENSE",
  "description": "Nubank",
  "amount": 1354.27
}
```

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

---

## Validação de entrada e tratamento de erros

A API utiliza **Bean Validation** para garantir a consistência dos dados de entrada.

Quando o payload é inválido, a API retorna **HTTP 400 (Bad Request)** com um JSON padronizado, contendo os campos inválidos e suas respectivas mensagens de erro.

Exemplo de payload inválido:

```json
{
  "type": "EXPENSE",
  "description": "",
  "amount": -1
}
```

Exemplo de resposta:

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

Com a aplicação em execução, acesse:

```
http://localhost:8080/swagger-ui/index.html
```

---

## Como executar o projeto

### Pré-requisitos

* Java 17+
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
* Swagger / OpenAPI (`springdoc`)
* Maven
* Git / GitHub

---

## Observações

* Os dados são armazenados **em memória** (sem banco de dados nesta versão).
* O projeto está sendo desenvolvido de forma incremental, com commits pequenos e evolutivos.
* O objetivo é aprendizado prático e construção de portfólio backend em Java.

---

## Próximos passos planejados

* Introdução de DTOs (separação entre contrato da API e modelo de domínio)
* Tratamento de erros de recurso não encontrado (HTTP 404)
* Persistência com banco de dados (JPA)
* Paginação e ordenação de resultados
* Testes automatizados

---

### Próximo passo imediato (desenvolvimento)

👉 Introduzir **DTOs** (`TransactionRequest` e `TransactionResponse`) para tornar o contrato da API mais estável e desacoplado do modelo interno.
