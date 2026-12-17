# Enviando este projeto ao GitHub (`projeto-carros-api`)

O repositório local já está com **commit pronto na branch `main`** e o remoto `origin`
configurado para `https://github.com/elinaldocosta85-svg/projeto-carros-api.git`.
Falta apenas autenticar no GitHub e enviar o primeiro push (o repositório remoto está vazio, então não há conflito).

## Opção 1 — Personal Access Token (envio direto por terminal)

1. No GitHub: **Settings → Developer settings → Personal access tokens → Tokens (classic) → Generate new token**,
   com escopo **`repo`** e validade curta (ex.: 7 dias).
2. Na pasta deste projeto, execute:

   ```bash
   git push https://SEU_TOKEN_AQUI@github.com/elinaldocosta85-svg/projeto-carros-api.git main
   ```

3. Após o push, revogue o token em **Developer settings → Tokens (classic) → Revoke**.

> Se você colar o token nesta conversa, o envio é feito imediatamente; depois basta revogá-lo.

## Opção 2 — GitHub CLI (mais simples no seu computador)

```bash
gh auth login          # siga as instruções (GitHub.com → HTTPS → Login with web browser)
git push -u origin main
```

## Opção 3 — GitHub Desktop

1. **File → Add Local Folder…** e selecione esta pasta (`projeto-carros-completo`).
2. **Publish repository** e vincule a `elinaldocosta85-svg/projeto-carros-api` (repositório vazio).

## Depois que o código estiver no GitHub

1. **Render:** crie um Web Service a partir deste repositório:
   - Build Command: `mvn clean package -DskipTests`
   - Start Command: `java -jar target/projeto-carros-api-0.0.1-SNAPSHOT.jar`
   - Environment: `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD` (banco PostgreSQL do Render).
2. **Interface:** em `ui/script.js`, altere a constante `API` para a URL publicada,
   ex.: `https://projeto-carros-api.onrender.com/api/carros`, e publique a pasta `ui/` em GitHub Pages ou Render Static Site.
