Sistema web simples de cadastro e listagem de funcionários, feito com Java, Spring Boot, JPA e banco H2 (com opção de MySQL).
# Sistema de Gestão de Funcionários

Aplicação web simples para **cadastrar, listar, buscar, editar e remover funcionários**, construída com Java e Spring Boot. O frontend (HTML, CSS e JavaScript puro) é servido pela própria aplicação, então basta rodar o projeto para usar.

## Funcionalidades

- Cadastro de funcionários (nome, CPF, e-mail, telefone, cargo, departamento, salário e data de admissão)
- Listagem em tabela
- Busca por nome, cargo ou departamento
- Edição e exclusão
- Validação de campos obrigatórios e bloqueio de CPF e e-mail duplicados
- API REST completa

## Tecnologias

- Java 21
- Spring Boot 3.2 (Web, Data JPA, Validation)
- Banco de dados H2 (padrão) ou MySQL
- Maven
- HTML, CSS e JavaScript

## Como rodar

**Pré-requisitos:** Java 21 e Maven (ou use o IntelliJ, que cuida do Maven).

```bash
git clone <URL-DO-SEU-REPOSITORIO>
cd funcionarios
mvn spring-boot:run
```

Depois acesse: http://localhost:8080

No IntelliJ, abra a pasta como projeto Maven e execute a classe `FuncionariosApplication`.

## Banco de dados

Por padrão o projeto usa o **H2 em memória**, sem precisar instalar nada. Os dados são apagados ao parar a aplicação.

Console do H2: http://localhost:8080/h2-console

| Campo    | Valor                      |
|----------|----------------------------|
| JDBC URL | `jdbc:h2:mem:funcionariosdb` |
| User     | `sa`                       |
| Password | (em branco)                |

### Usando MySQL

1. Tenha o MySQL instalado e em execução.
2. Adicione a dependência `mysql-connector-j` no `pom.xml`.
3. Ajuste o `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/funcionariosdb?createDatabaseIfNotExist=true
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

> Não publique sua senha real no GitHub. Use variáveis de ambiente ou um arquivo local fora do versionamento.

## API REST

| Método | Endpoint                          | Descrição                    |
|--------|-----------------------------------|------------------------------|
| GET    | `/api/funcionarios`               | Lista todos                  |
| GET    | `/api/funcionarios?busca=termo`   | Busca por nome/cargo/depto   |
| GET    | `/api/funcionarios/{id}`          | Busca por ID                 |
| POST   | `/api/funcionarios`               | Cadastra um funcionário      |
| PUT    | `/api/funcionarios/{id}`          | Atualiza um funcionário      |
| DELETE | `/api/funcionarios/{id}`          | Remove um funcionário        |

Exemplo de corpo (POST/PUT):

```json
{
  "nome": "João da Silva",
  "cpf": "123.456.789-00",
  "email": "joao@empresa.com",
  "cargo": "Analista",
  "departamento": "Tecnologia",
  "salario": 5000.00,
  "telefone": "(31) 99999-9999",
  "dataAdmissao": "2024-01-15"
}
```

## Estrutura do projeto

```
src/main/
├── java/com/exemplo/funcionarios/
│   ├── FuncionariosApplication.java
│   ├── model/Funcionario.java
│   ├── repository/FuncionarioRepository.java
│   ├── service/FuncionarioService.java
│   └── controller/FuncionarioController.java
└── resources/
    ├── application.properties
    └── static/index.html
```
