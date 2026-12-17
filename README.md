# Projeto Carros — API + Interface

Solução completa do projeto acadêmico de cadastro e gerenciamento de carros:

- **Backend (tarefas 1–8):** API REST em Spring Boot 3.5.6 + PostgreSQL.
- **Frontend (tarefas 9–16):** Interface em HTML, CSS e JavaScript puro, na pasta `ui/`.

- Quadro Trello: https://trello.com/b/TCv25gRD/projeto-carros-api
- Repositório da API: https://github.com/elinaldocosta85-svg/projeto-carros-api

## Stack

| Parte | Tecnologias |
|---|---|
| Backend | Java 21, Spring Boot 3.5.6 (Web, Data JPA, Validation), springdoc OpenAPI |
| Banco | PostgreSQL |
| Frontend | HTML5, CSS3 (Grid/Flex, responsivo), JavaScript (fetch) |
| Testes | JUnit 5 + Mockito |

## Tarefas do Trello atendidas

| # | Tarefa | Entrega |
|---|---|---|
| 1 | Criar projeto Spring Boot com dependências | `pom.xml` |
| 2 | Configurar PostgreSQL e criar banco | `application.properties` + `db/init.sql` |
| 3 | Criar entidade Carro | `src/main/java/com/projetocarros/model/Carro.java` |
| 4 | Criar Carro Repository | `repository/CarroRepository.java` |
| 5 | Endpoint POST — Cadastrar | `POST /api/carros` |
| 6 | Endpoints GET — Listar e Buscar por ID | `GET /api/carros`, `GET /api/carros/{id}` |
| 7 | PUT (Editar) e DELETE (Excluir) | `PUT /api/carros/{id}`, `DELETE /api/carros/{id}` |
| 8 | Swagger, testes no Postman e README | Swagger UI, `postman/`, testes e este README |
| 9 | Estrutura de pastas da interface | Pasta `ui/` com `index.html`, `style.css`, `script.js` |
| 10 | Tela inicial (`index.html`) | Cabeçalho, formulário e lista de veículos |
| 11 | Formulário de cadastro | Marca, modelo, ano, placa, cor, valor e descrição |
| 12 | Validação de campos | Validações no `script.js` + `@Valid` no backend |
| 13 | Integrar UI com a API | `fetch` nos métodos POST, GET, PUT, DELETE |
| 14 | Tela de listagem de carros | Grid de cards com valor formatado em BRL |
| 15 | Edição de carro | Botão "Editar" preenche o formulário e envia PUT |
| 16 | Exclusão com confirmação e responsividade | `confirm()` no DELETE; media query até 700px |

## Estrutura do repositório

```
projeto-carros-api/
├── pom.xml                     # backend (tarefas 1–8)
├── render.yaml                # blueprint do Render
├── system.properties          # Java 21 no Render
├── db/init.sql                # criação do banco local
├── postman/                   # coleção para testar os endpoints
├── src/
│   ├── main/java/com/projetocarros/
│   │   ├── ProjetoCarrosApiApplication.java
│   │   ├── config/            # CORS e Swagger/OpenAPI
│   │   ├── controller/        # CarroController
│   │   ├── dto/                # CarroRequest e CarroResponse
│   │   ├── exception/          # handler global de erros
│   │   ├── model/              # Carro
│   │   ├── repository/         # CarroRepository
│   │   └── service/            # CarroService
│   ├── main/resources/application.properties
│   └── test/java/.../CarroServiceTest.java
└── ui/                         # interface (tarefas 9–16)
    ├── index.html
    ├── style.css
    ├── script.js
    └── README.md
```

## Endpoints da API

Base: `/api/carros`

| Método | Caminho | Descrição | Sucesso | Erros |
|---|---|---|---|---|
| POST | `/api/carros` | Cadastrar carro | `201` | `400`, `409` (placa duplicada) |
| GET | `/api/carros` | Listar todos | `200` | — |
| GET | `/api/carros/{id}` | Buscar por ID | `200` | `404` |
| PUT | `/api/carros/{id}` | Editar carro | `200` | `400`, `404`, `409` |
| DELETE | `/api/carros/{id}` | Excluir carro | `204` | `404` |

Corpo enviado pelo formulário (`POST` e `PUT`):

```json
{
  "marca": "Toyota",
  "modelo": "Corolla",
  "ano": 2022,
  "placa": "ABC1234",
  "cor": "Prata",
  "preco": 120000.00,
  "descricao": "Sedan completo, único dono."
}
```

## Executando localmente

### Backend

Pré-requisitos: JDK 21, Maven 3.9+, PostgreSQL 14+.

```bash
psql -U postgres -f db/init.sql     # cria o banco carros_db
mvn spring-boot:run                 # sobe a API em http://localhost:8080
```

Swagger UI: `http://localhost:8080/swagger-ui.html`

### Frontend (pasta ui/)

Abra `ui/index.html` no navegador (ou use a extensão Live Server do VS Code).
A constante `API` no topo de `ui/script.js` aponta para `http://localhost:8080/api/carros`;
o backend já libera CORS em `config/CorsConfig.java`.

### Testes e Postman

```bash
mvn test        # 9 testes unitários da camada de serviço
```

Importe `postman/projeto-carros-api.postman_collection.json` no Postman para testar os endpoints.

## Publicando no GitHub

Na raiz deste projeto:

```bash
git init
git add .
git commit -m "Projeto Carros: API Spring Boot + interface, tarefas 1–16"
git branch -M main
git remote add origin https://github.com/elinaldocosta85-svg/projeto-carros-api.git
git push -u origin main
```

## Deploy no Render (backend)

1. Crie um banco PostgreSQL no Render e anote `Host`, `Database`, `Username`, `Password`, `Port`.
2. Crie um **Web Service** conectado a este repositório:
   - Build Command: `mvn clean package -DskipTests`
   - Start Command: `java -jar target/projeto-carros-api-0.0.1-SNAPSHOT.jar`
3. Variáveis de ambiente:

   | Variável | Valor |
   |---|---|
   | `SPRING_DATASOURCE_URL` | `jdbc:postgresql://<host>:<port>/<database>?sslmode=require` |
   | `SPRING_DATASOURCE_USERNAME` | usuário do banco |
   | `SPRING_DATASOURCE_PASSWORD` | senha do banco |

4. `system.properties` fixa `java.runtime.version=21`.
5. No `ui/script.js`, troque a constante `API` para a URL publicada e publique a interface em GitHub Pages ou Render Static Site.

> Plano gratuito do Render suspende o serviço após inatividade; o primeiro acesso pode demorar ~1 minuto.
