
# Task Manager API

API REST para gerenciamento de tarefas, desenvolvida em Java com Spring Boot. O projeto tem como objetivo aplicar conceitos de Engenharia de Software, arquitetura em camadas, desenvolvimento de APIs REST, persistência de dados e testes automatizados.

O desenvolvimento utiliza o **GitHub Copilot integrado ao IntelliJ IDEA** como assistente de programação, auxiliando na implementação, documentação, testes e refatoração do código.

## Tecnologias utilizadas

- **Java 21** — Linguagem de programação.
- **Spring Boot** — Framework para desenvolvimento da API.
- **Spring Web** — Construção de endpoints REST.
- **Spring Data JPA** — Persistência e acesso a dados.
- **Hibernate** — Implementação ORM.
- **PostgreSQL** — Banco de dados relacional.
- **Jakarta Bean Validation** — Validação de dados.
- **Maven** — Gerenciamento de dependências.
- **JUnit 5** — Testes automatizados.
- **Mockito** — Simulação de dependências nos testes.
- **Git** — Controle de versão.
- **GitHub Copilot** — Assistente de desenvolvimento com IA.
- **IntelliJ IDEA** — Ambiente de desenvolvimento.

## Objetivo do projeto

Desenvolver uma API REST que permita gerenciar tarefas, oferecendo operações de criação, consulta, atualização, conclusão e exclusão.

O projeto também busca praticar os seguintes conceitos:

- Arquitetura em camadas.
- Programação Orientada a Objetos (POO).
- Princípios SOLID.
- Clean Code.
- Desenvolvimento de APIs REST.
- Mapeamento objeto-relacional (ORM).
- Persistência de dados.
- Tratamento de exceções.
- Validação de dados.
- Testes unitários e de integração.
- Engenharia de software.

## Funcionalidades

- [x] Estrutura inicial do projeto Spring Boot.
- [ ] Criar uma tarefa.
- [ ] Listar todas as tarefas.
- [ ] Consultar tarefa por identificador.
- [ ] Atualizar uma tarefa.
- [ ] Concluir uma tarefa.
- [ ] Excluir uma tarefa.
- [ ] Filtrar tarefas por status.
- [ ] Filtrar tarefas por prioridade.
- [ ] Validar dados de entrada.
- [ ] Tratar exceções da aplicação.
- [ ] Implementar testes automatizados.
- [ ] Documentar a API com Swagger/OpenAPI.

## Arquitetura do projeto

O projeto utiliza arquitetura em camadas, separando as responsabilidades de apresentação, regras de negócio e persistência.

```text
src/main/java/br/com/taskmanager/api
│
├── config/
│
├── controller/
│   └── TaskController.java
│
├── service/
│   └── TaskService.java
│
├── repository/
│   └── TaskRepository.java
│
├── domain/
│   ├── entity/
│   │   └── Task.java
│   │
│   └── enums/
│       ├── TaskStatus.java
│       └── TaskPriority.java
│
├── dto/
│   ├── request/
│   │   ├── CreateTaskRequest.java
│   │   └── UpdateTaskRequest.java
│   │
│   └── response/
│       └── TaskResponse.java
│
└── exception/
    ├── GlobalExceptionHandler.java
    └── TaskNotFoundException.java
```

### Responsabilidades das camadas

| Camada | Responsabilidade |
|---|---|
| Controller | Receber e responder requisições HTTP. |
| Service | Implementar as regras de negócio. |
| Repository | Realizar operações de persistência. |
| Entity | Representar as entidades do banco de dados. |
| DTO | Transportar dados entre cliente e API. |
| Exception | Centralizar o tratamento de erros. |
| Config | Centralizar configurações da aplicação. |

## Modelo de domínio

### Entidade Task

| Campo | Tipo | Descrição |
|---|---|---|
| id | UUID | Identificador único. |
| title | String | Título da tarefa. |
| description | String | Descrição da tarefa. |
| status | TaskStatus | Situação atual. |
| priority | TaskPriority | Prioridade. |
| dueDate | LocalDate | Data de vencimento. |
| createdAt | LocalDateTime | Data de criação. |
| updatedAt | LocalDateTime | Data da última atualização. |

### Status das tarefas

- `PENDING` — Tarefa pendente.
- `IN_PROGRESS` — Tarefa em andamento.
- `COMPLETED` — Tarefa concluída.

### Prioridades

- `LOW` — Baixa.
- `MEDIUM` — Média.
- `HIGH` — Alta.

## Endpoints da API

Base URL:

```text
http://localhost:8080/api/tasks
```

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/tasks` | Criar tarefa. |
| GET | `/api/tasks` | Listar tarefas. |
| GET | `/api/tasks/{id}` | Buscar tarefa por ID. |
| PUT | `/api/tasks/{id}` | Atualizar tarefa. |
| PATCH | `/api/tasks/{id}/complete` | Concluir tarefa. |
| DELETE | `/api/tasks/{id}` | Excluir tarefa. |

### Filtros

A consulta de tarefas também poderá utilizar parâmetros opcionais:

```http
GET /api/tasks?status=PENDING
GET /api/tasks?priority=HIGH
GET /api/tasks?status=PENDING&priority=HIGH
```

## Pré-requisitos

Antes de executar o projeto, certifique-se de possuir:

- Java JDK 21.
- Maven (ou utilização do Maven Wrapper).
- PostgreSQL.
- IntelliJ IDEA ou outra IDE compatível.
- Git.

## Configuração do ambiente

### 1. Clonar o repositório

```bash
git clone URL_DO_REPOSITORIO
```

Acesse a pasta:

```bash
cd task-manager-api
```

### 2. Criar o banco de dados

No PostgreSQL, execute:

```sql
CREATE DATABASE task_manager;
```

### 3. Configurar as variáveis de ambiente

Configure as seguintes variáveis:

```properties
DB_URL=jdbc:postgresql://localhost:5432/task_manager
DB_USERNAME=postgres
DB_PASSWORD=sua_senha
```

A aplicação utiliza essas variáveis para estabelecer a conexão com o banco de dados.

### 4. Executar a aplicação

Utilizando Maven Wrapper no Windows:

```bash
mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

Após a inicialização, a API estará disponível em:

```text
http://localhost:8080
```

## Executando os testes

Para executar os testes automatizados:

```bash
mvnw.cmd clean test
```

No Linux ou macOS:

```bash
./mvnw clean test
```

Os testes têm como objetivo verificar o comportamento das regras de negócio, a integração entre as camadas e o funcionamento dos endpoints.

## GitHub Copilot

O GitHub Copilot é utilizado como assistente de desenvolvimento durante a construção do projeto.

Principais aplicações:

- Planejamento da arquitetura.
- Geração de classes e métodos.
- Implementação de regras de negócio.
- Criação de DTOs e validações.
- Sugestões de refatoração.
- Identificação de possíveis problemas.
- Geração de testes automatizados.
- Apoio à documentação técnica.

As sugestões geradas pela IA são revisadas, testadas e validadas antes de serem incorporadas ao projeto.

## Evoluções futuras

Funcionalidades planejadas para as próximas versões:

- [ ] Cadastro e gerenciamento de usuários.
- [ ] Associação de tarefas aos usuários.
- [ ] Autenticação e autorização com Spring Security.
- [ ] Autenticação utilizando JWT.
- [ ] Paginação e ordenação.
- [ ] Documentação com Swagger/OpenAPI.
- [ ] Migrações de banco de dados com Flyway.
- [ ] Containerização com Docker.
- [ ] Testes de integração com Testcontainers.
- [ ] Integração contínua com GitHub Actions.
- [ ] Monitoramento com Spring Boot Actuator.

## Licença

Este projeto foi desenvolvido para fins educacionais e de prática de Engenharia de Software.

---

**Task Manager API**  
Java | Spring Boot | PostgreSQL | REST API | GitHub Copilot
