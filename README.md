# CatalogDisc

API REST para catalogação de discos musicais. Permite cadastrar, listar, buscar, atualizar e excluir discos, com os dados armazenados em um banco MySQL.

Desenvolvida com **Java** e **Spring Boot**, seguindo a arquitetura em camadas (controller, service, repository e model).

## Funcionalidades

- Cadastrar um disco (nome, gênero, ano, artista e review)
- Listar todos os discos
- Buscar um disco por id
- Atualizar um disco
- Excluir um disco
- Validação dos dados de entrada (campos obrigatórios, ano válido, tamanho máximo da review)
- Respostas HTTP adequadas (201, 204, 400, 404)

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Spring Web
- Spring Data JPA (Hibernate)
- Bean Validation
- MySQL 8
- Maven (Maven Wrapper incluso)

## Estrutura do projeto

```
src/main/java/ads/catalogdisc/
 ├── controller/   # endpoints REST
 ├── service/      # regras de negócio
 ├── repository/   # acesso ao banco (Spring Data JPA)
 ├── model/        # entidade Disco
 ├── exception/    # exceções personalizadas
 └── CatalogdiscApplication.java
```

## Pré-requisitos

- JDK 21 ou superior
- MySQL Server 8+
- Git

Não é necessário instalar o Maven, pois o projeto inclui o `mvnw`.

## Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/JoaoAbreu-sccp/CatalogDiscV2.git
cd CatalogDiscV2
```

### 2. Criar o banco de dados

No MySQL, execute:

```sql
CREATE DATABASE catalogdisc;

CREATE USER 'discos_user'@'localhost' IDENTIFIED BY 'sua_senha';
GRANT ALL PRIVILEGES ON catalogdisc.* TO 'discos_user'@'localhost';
FLUSH PRIVILEGES;
```

A tabela `discos` é criada automaticamente pelo Hibernate na primeira execução.

### 3. Configurar a conexão

Edite `src/main/resources/application.properties` com o seu usuário e senha do MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/catalogdisc?useSSL=false&serverTimezone=America/Bahia&allowPublicKeyRetrieval=true
spring.datasource.username=discos_user
spring.datasource.password=sua_senha
```

### 4. Rodar a aplicação

```bash
# Linux / Mac
./mvnw spring-boot:run

# Windows (PowerShell)
.\mvnw spring-boot:run
```

Quando aparecer `Started CatalogdiscApplication`, a API estará disponível em `http://localhost:8080`.

## Endpoints

Base URL: `http://localhost:8080/api/discos`

| Operação | Método | URL | Resposta de sucesso |
|---|---|---|---|
| Criar disco | POST | `/api/discos` | 201 Created |
| Listar todos | GET | `/api/discos` | 200 OK |
| Buscar por id | GET | `/api/discos/{id}` | 200 OK |
| Atualizar | PUT | `/api/discos/{id}` | 200 OK |
| Excluir | DELETE | `/api/discos/{id}` | 204 No Content |

Se o id não existir, a API responde **404 Not Found**. Se algum dado for inválido, responde **400 Bad Request**.

### Exemplo de corpo (POST / PUT)

```json
{
  "nome": "Clube da Esquina",
  "genero": "MPB",
  "ano": 1972,
  "artista": "Milton Nascimento e Lô Borges",
  "review": "Obra-prima da música brasileira."
}
```

### Regras de validação

| Campo | Regra |
|---|---|
| `nome` | obrigatório, até 150 caracteres |
| `genero` | obrigatório, até 60 caracteres |
| `ano` | obrigatório, entre 1900 e 2100 |
| `artista` | obrigatório, até 150 caracteres |
| `review` | opcional, até 2000 caracteres |

## Testando a API

Você pode usar o Postman, o Insomnia ou a extensão **REST Client** do VS Code. Para o REST Client, use o arquivo `discos.http` na raiz do projeto: com a aplicação rodando, clique em **Send Request** acima de cada requisição.

## Autor

Desenvolvido por [João Vitor Souza de Abreu](https://github.com/JoaoAbreu-sccp).
