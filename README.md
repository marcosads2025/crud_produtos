# CRUD de Produtos

API REST em Java com Spring Boot para gerenciamento de produtos (cadastro, listagem, busca por nome, atualização e exclusão), com persistência em PostgreSQL gerenciado no Supabase.

## O que o projeto faz

- Cadastro de produtos com nome, preço e descrição.
- Listagem de todos os produtos e busca por ID.
- Busca por nome (contém, sem diferenciar maiúsculas/minúsculas).
- Atualização e exclusão de produtos.
- Validação dos dados de entrada com Bean Validation (nome obrigatório, preço obrigatório e maior que zero).
- Estrutura em camadas (Controller, Service, Repository).

## Stack

- Java 17
- Spring Boot 4.0.5 (Web MVC, Data JPA, Validation)
- PostgreSQL (Supabase) via driver JDBC
- JPA / Hibernate (`ddl-auto=update`)
- Lombok
- Maven (com wrapper `mvnw`)

## Banco de dados

O projeto usa **PostgreSQL gerenciado no Supabase** (`jdbc:postgresql://db.qdylgpswdjysgihkauki.supabase.co:5432/postgres`). Por isso o `docker-compose.yml` sobe **apenas a aplicação** — não há Postgres local neste projeto. A conexão é configurada por variáveis de ambiente (veja abaixo).

> Atenção: o `application.properties` traz a URL, o usuário e a senha do Supabase fixos no código. O recomendado é remover a senha do repositório e passar tudo por variáveis de ambiente.

## Pré-requisitos

- JDK 17
- Maven 3.9+ (ou o wrapper `./mvnw`)
- Acesso ao banco Supabase (ou outro PostgreSQL, ajustando as variáveis abaixo)

## Como rodar

### Local

```bash
./mvnw spring-boot:run
```

Por padrão a aplicação usa a conexão definida em `src/main/resources/application.properties`. Para apontar para outro banco, defina as variáveis de ambiente antes de rodar:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://<host>:5432/postgres
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=<senha>
./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

### Com Docker

```bash
SUPABASE_DB_PASSWORD=<senha> docker compose up --build
```

Isso sobe só a aplicação (porta `8080`), conectando no Supabase. Para parar:

```bash
docker compose down
```

## Endpoints principais

Base: `http://localhost:8080`

| Método | Rota | Descrição |
| ------ | ---- | --------- |
| GET | `/api/produtos` | Lista todos os produtos |
| GET | `/api/produtos/{id}` | Busca produto por ID |
| GET | `/api/produtos/buscar?nome={nome}` | Busca produtos por nome |
| POST | `/api/produtos` | Cria produto (201). Corpo: `nome`, `preco`, `descricao` |
| PUT | `/api/produtos/{id}` | Atualiza produto |
| DELETE | `/api/produtos/{id}` | Exclui produto (204) |

Exemplo de corpo (POST/PUT):

```json
{
  "nome": "Teclado mecânico",
  "preco": 349.90,
  "descricao": "Teclado ABNT2 com switches blue"
}
```

## Testes

```bash
./mvnw test
```

Hoje o projeto conta apenas com o teste padrão de contexto do Spring Boot (`AppprodutoApplicationTests.contextLoads`). Não há testes de regra de negócio, de controller ou de integração. O teste de contexto exige conexão com o banco Supabase — o CI vai tentar alcançá-lo a cada execução.

## Integração contínua

O workflow de CI (`.github/workflows/ci.yml`) roda `mvn -B test` com JDK 17 a cada push e pull request para a `main`. O conteúdo do workflow está no corpo do PR de organização, pois ele precisa ser adicionado pela interface web do GitHub.

## Próximos passos

- Implementação de DTOs
- Configuração do Spring Security
- Tratamento global de exceções
- Testes automatizados

## Estrutura do projeto

```
src/main/java/com/auth/appproduto/
├── AppprodutoApplication.java
├── controller/  # ProdutoController (/api/produtos) — arquivo rodutoController.java
├── model/       # Produto (tabela produtos: id, nome, preco, descricao)
├── repository/  # ProdutoRepository (Spring Data JPA)
└── service/     # ProduceService
src/main/resources/
└── application.properties  # Datasource Supabase (PostgreSQL)
```
