# ByteBank Patterns API

Projeto final desenvolvido para o módulo **Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework**.

A aplicação simula uma API bancária simples, permitindo criar contas, consultar saldo, realizar depósitos e saques. O objetivo principal é demonstrar o uso de padrões de projeto em uma aplicação Java com Spring Boot.

## Tecnologias utilizadas

- Java
- Spring Boot
- Maven
- API REST

## Padrões de Projeto aplicados

### Strategy

O padrão Strategy foi utilizado para aplicar regras diferentes de tarifa de saque conforme o tipo da conta.

Cada tipo de conta possui uma estratégia própria:

- Conta Corrente: tarifa de 2%
- Conta Poupança: sem tarifa
- Conta Investimento: tarifa de 1%

Classes utilizadas:

- `TarifaStrategy`
- `TarifaContaCorrente`
- `TarifaContaPoupanca`
- `TarifaContaInvestimento`
- `TarifaService`

Com isso, novas regras de tarifa podem ser adicionadas sem alterar diretamente a lógica principal da aplicação.

---

### Facade

O padrão Facade foi utilizado para simplificar o acesso às operações bancárias.

A classe `BancoFacade` centraliza as chamadas para as operações da conta, escondendo a complexidade interna dos serviços.

Classe utilizada:

- `BancoFacade`

O controller não precisa conhecer todos os detalhes da regra de negócio, apenas chama a fachada.

---

### Singleton

O padrão Singleton é aplicado de forma natural pelo Spring Framework.

Classes anotadas com `@Service`, `@Repository` e `@Component` são gerenciadas pelo container do Spring como Beans. Por padrão, esses Beans possuem escopo Singleton, ou seja, apenas uma instância é criada e reutilizada durante a execução da aplicação.

Exemplos no projeto:

- `ContaService`
- `TarifaService`
- `ContaRepository`
- `BancoFacade`

---

## Funcionalidades

- Criar conta bancária
- Listar contas
- Buscar conta por ID
- Consultar saldo
- Realizar depósito
- Realizar saque com tarifa baseada no tipo da conta

## Endpoints

### Criar conta

```http
POST /contas
```

Exemplo de corpo da requisição:

```json
{
  "titular": "Kaua",
  "tipoConta": "corrente",
  "saldoInicial": 1000
}
```

---

### Listar contas

```http
GET /contas
```

---

### Buscar conta por ID

```http
GET /contas/1
```

---

### Consultar saldo

```http
GET /contas/1/saldo
```

---

### Depositar

```http
POST /contas/1/depositar
```

Exemplo de corpo da requisição:

```json
{
  "valor": 500
}
```

---

### Sacar

```http
POST /contas/1/sacar
```

Exemplo de corpo da requisição:

```json
{
  "valor": 100
}
```

A tarifa será calculada automaticamente conforme o tipo da conta.

---

## Como executar o projeto

No terminal, dentro da pasta do projeto, execute:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
.\mvnw.cmd spring-boot:run
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

---

## Exemplos de teste no PowerShell

### Criar conta

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/contas" -Method Post -ContentType "application/json" -Body '{"titular":"Kaua","tipoConta":"corrente","saldoInicial":1000}'
```

### Listar contas

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/contas" -Method Get
```

### Depositar

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/contas/1/depositar" -Method Post -ContentType "application/json" -Body '{"valor":500}'
```

### Sacar

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/contas/1/sacar" -Method Post -ContentType "application/json" -Body '{"valor":100}'
```

### Consultar saldo

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/contas/1/saldo" -Method Get
```

---

## Autor

Desenvolvido por Kauã Alves Mendes.