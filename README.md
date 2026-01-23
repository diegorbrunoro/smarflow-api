# Smartflow API

API REST para controle de lançamentos financeiros (**receitas e despesas**), desenvolvida em **Java 17** com **Spring Boot**, com documentação automática via **Swagger**.

Projeto criado com foco em **aprendizado prático**, organização em camadas e evolução incremental para portfólio.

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
* Validação de entrada (Bean Validation):

  * `type` obrigatório
  * `description` obrigatório (não pode ser vazio)
  * `amount` obrigatório e positivo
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

## Validação de entrada

A API utiliza **Bean Validation** para garantir consistência dos dados.

Quando o payload é inválido, a API retorna **HTTP 400 (Bad Request)**.

Exemplo inválido:

```json
{
  "type": "EXPENSE",
  "description": "",
  "amount": -1
}
```

---

## Documentação (Swagger)

Com a aplicação rodando, acesse:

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

* Os dados são armazenados **em memória** (não há banco de dados nesta versão).
* O projeto está em evolução e novas funcionalidades serão adicionadas gradualmente.
* O objetivo é aprendizado e construção de portfólio backend em Java.

---

## Próximos passos planejados

* Melhorar mensagens de erro da validação (handler global)
* Persistência com banco de dados
* Filtros e paginação
* Paginação e ordenação de resultados
