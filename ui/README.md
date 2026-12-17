# Projeto Carros UI

Interface web do Projeto Carros (tarefas 9 a 16 do Trello), em **HTML + CSS + JavaScript puro**, que consome a API Spring Boot (`projeto-carros-api`).

## Stack

- HTML5 sem frameworks
- CSS3 (Grid e Flexbox, layout responsivo)
- JavaScript com `fetch` (sem dependências externas)

## Tarefas atendidas (Trello — UI)

| # | Tarefa | Entrega neste projeto |
|---|---|---|
| 9 | Estrutura de pastas e arquivos da interface | `index.html`, `style.css`, `script.js`, `README.md` |
| 10 | Tela inicial (`index.html`) | Cabeçalho, formulário de cadastro e lista de veículos |
| 11 | Formulário de cadastro | Marca, modelo, ano, placa, cor, valor e descrição opcional |
| 12 | Validação de campos | `validarCampos()`: obrigatórios, ano entre 1886 e ano+1, placa de 7 a 10 caracteres, valor maior que zero; erros da API exibidos na tela |
| 13 | Integrar UI com a API | `fetch` para POST, GET, PUT e DELETE em `/api/carros` |
| 14 | Tela de listagem de carros | Grid de cards com dados e valor formatado em BRL; estado de lista vazia |
| 15 | Edição de carro | Botão "Editar" preenche o formulário e envia `PUT /api/carros/{id}` |
| 16 | Exclusão com confirmação e finalização | `confirm()` antes do `DELETE`; media query para telas até 700px |

## Como rodar localmente

1. Suba a API primeiro (raiz deste repositório, projeto Spring Boot):

   ```bash
   mvn spring-boot:run
   ```

   A API fica em `http://localhost:8080` e já tem CORS liberado (`config/CorsConfig.java`).

2. Abra o `index.html` diretamente no navegador, ou use a extensão **Live Server** do VS Code (recomendado) para servir a pasta em, por exemplo, `http://localhost:5500`.

## Configurando a URL da API

No topo do `script.js`:

```js
const API = "http://localhost:8080/api/carros";
```

Após publicar a API no Render, troque para a URL do serviço:

```js
const API = "https://seu-servico.onrender.com/api/carros";
```

## Endpoints consumidos

| Ação | Método | Caminho |
|---|---|---|
| Cadastrar | POST | `/api/carros` |
| Listar | GET | `/api/carros` |
| Editar | PUT | `/api/carros/{id}` |
| Excluir | DELETE | `/api/carros/{id}` |

## Estrutura

```
projeto-carros-ui/
├── index.html      # tela inicial e formulário
├── style.css       # estilos e responsividade
├── script.js       # integração com a API, validações e CRUD na tela
└── README.md
```

## Publicação opcional da interface

A página pode ser publicada em GitHub Pages ou em um serviço estático do Render (Static Site). Lembre-se de atualizar a constante `API` para a URL da API publicada.
