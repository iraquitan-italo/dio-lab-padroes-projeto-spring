# API de Cadastro de Clientes — Spring Boot

Projeto desenvolvido durante o bootcamp **Itaú - Java com Inteligência Artificial**, da [DIO](https://www.dio.me/), com foco na construção de uma API REST utilizando Java e Spring Boot.

## Sobre o projeto

A aplicação permite realizar operações de gerenciamento de clientes (CRUD), utilizando Spring Data JPA para persistência de dados e integração com a API ViaCEP para consulta automática de endereços a partir do CEP informado.

O projeto também utiliza o Spring Cloud OpenFeign para facilitar a comunicação com serviços externos.

## Tecnologias utilizadas

- Java 11
- Spring Boot 2.5.4
- Apache Maven
- Spring Web
- Spring Data JPA
- Spring Cloud OpenFeign
- H2 Database
- Springdoc OpenAPI / Swagger
- JUnit 5

## Funcionalidades

- Cadastro de clientes.
- Consulta de todos os clientes.
- Consulta de cliente por ID.
- Atualização de cadastro.
- Exclusão de clientes.
- Consulta de endereço por CEP através da API ViaCEP.
- Persistência de clientes e endereços com Spring Data JPA.

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/example/Projeto_Spring/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── service/
│   │   │   └── impl/
│   │   └── Application.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
```

## Como executar

### Pré-requisitos

- Java JDK 11 ou compatível com a configuração do projeto.
- IntelliJ IDEA ou outra IDE Java.
- Git (opcional).

### 1. Clone o repositório

```bash
git clone https://github.com/iraquitan-italo/dio-lab-padroes-projeto-spring.git
```

### 2. Entre na pasta

```bash
cd dio-lab-padroes-projeto-spring
```

### 3. Execute a aplicação

Windows:

```bash
mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

A aplicação utiliza a porta padrão 8080.

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/clientes` | Lista todos os clientes |
| GET | `/clientes/{id}` | Busca cliente por ID |
| POST | `/clientes` | Cadastra um cliente |
| PUT | `/clientes/{id}` | Atualiza um cliente |
| DELETE | `/clientes/{id}` | Exclui um cliente |

## Exemplo de cadastro

Requisição `POST /clientes`:

```json
{
  "nome": "João Silva",
  "cpf": "12345678900",
  "endereco": {
    "cep": "01001000"
  }
}
```

O serviço consulta o ViaCEP para obter os dados do endereço informado.

## Integração externa

**ViaCEP:** serviço utilizado para consultar informações de endereço a partir de um CEP.

Documentação: https://viacep.com.br/

## Documentação da API

O projeto possui dependência do Springdoc OpenAPI para documentação interativa.

Após iniciar a aplicação, verifique:

http://localhost:8080/swagger-ui.html

## Autor

Desenvolvido como projeto de estudo durante o bootcamp Itaú - Java com Inteligência Artificial, da DIO.

**GitHub:** https://github.com/iraquitan-italo

---

Projeto educacional desenvolvido para praticar Java, Spring Boot, APIs REST, persistência de dados e integração com serviços externos.
