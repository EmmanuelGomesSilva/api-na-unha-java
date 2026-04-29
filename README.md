# Transaction API na Unha — Java puro

Projeto desenvolvido para demonstrar como construir uma API HTTP com **Java puro**, sem Spring Boot, sem framework web e sem biblioteca externa para serialização JSON.

A proposta é entender, na prática, como funciona por trás de um framework Java: subir um servidor HTTP, criar rotas, receber requisições, ler o body, chamar a camada de service, tratar erros e devolver respostas ao cliente.

---

## Objetivo

Construir uma API REST completa aplicando:

- HTTP na prática
- Clean Architecture
- DDD básico
- Command Pattern
- Tratamento global de exceções
- JSON manual

---

## Estrutura do projeto

```text
api-na-unha-java/
└── src/
    ├── exception/
    │   ├── handler/
    │   │   ├── ApplicationExceptionHandler.java
    │   │   └── ErrorResponse.java
    │   ├── BaseException.java
    │   ├── BusinessException.java
    │   ├── ErrorCode.java
    │   ├── InvalidTransactionAmountException.java
    │   ├── InvalidTransactionDateException.java
    │   ├── InvalidTransactionDescriptionException.java
    │   └── InvalidTransactionTypeException.java
    │
    └── transaction/
        ├── TransactionApp.java
        ├── controller/
        │   └── TransactionHandler.java
        ├── domain/
        │   ├── Transaction.java
        │   └── TransactionType.java
        ├── mapper/
        │   ├── TransactionMapper.java
        │   └── TransactionMapperImpl.java
        ├── model/
        │   ├── TransactionCreateCommand.java
        │   ├── TransactionCreateResponse.java
        │   └── TransactionUpdateCommand.java
        ├── repository/
        │   ├── InMemoryTransactionRepository.java
        │   └── TransactionRepository.java
        └── service/
            ├── TransactionService.java
            └── TransactionServiceImpl.java
```

---

## Arquitetura

```text
HTTP Request
     ↓
HttpServer
     ↓
TransactionHandler
     ↓
TransactionService
     ↓
TransactionRepository
```

---

## Endpoints

### Criar transação

```http
POST /transactions
```

```json
{
  "amount": 245.90,
  "description": "Mercado",
  "type": "PIX",
  "transactionDate": "2026-04-29"
}
```

---

### Listar

```http
GET /transactions
```

---

### Buscar por ID

```http
GET /transactions/{id}
```

---

### Atualizar

```http
PUT /transactions/{id}
```

---

### Deletar

```http
DELETE /transactions/{id}
```

---

## Tratamento de erro

```text
Service lança exception
        ↓
BusinessException
        ↓
ApplicationExceptionHandler
        ↓
ErrorResponse
        ↓
JSON
```

---

## Exemplo de erro

```json
{
  "code": "CFO-FINANCE-005",
  "message": "Transação não encontrada",
  "timestamp": "2026-04-29T15:42:41",
  "path": "/transactions/{id}"
}
```

---

## O que foi feito na unha

| Implementado | Spring |
|---|---|
| HttpServer | Tomcat |
| Handler | @RestController |
| Roteamento manual | @RequestMapping |
| Body manual | @RequestBody |
| sendResponse | ResponseEntity |
| ExceptionHandler | @RestControllerAdvice |

---

## Como rodar

```text
TransactionApp
```

A API sobe em:

```text
http://localhost:8080
```

---

## Conceitos aplicados

- Clean Architecture
- DDD básico
- Command Pattern
- Repository Pattern
- Exception Pattern

---

## 📸 Execução da API

### Servidor rodando
![Servidor](./docs/servidor.png)

### Criação de transação (POST)
![POST](./docs/post.png)

### Validação de erro (422)
![Erro 422](./docs/erro422.png)

### Busca por ID inválido
![Not Found](./docs/notfound.png)

### Delete (204 No Content)
![Delete](./docs/delete.png)

## 👨‍💻 Autor

**Emmanuel Gomes**  
Desenvolvedor Java | APIs REST | Microsserviços

📌 Projeto criado para demonstrar na prática a construção de uma API HTTP sem frameworks e o entendimento de como funciona internamente um backend Java.