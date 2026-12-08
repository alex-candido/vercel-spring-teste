# vercel-spring-teste

Teste de hospedagem na Vercel: Spring Boot (Java 21) pelo Container Runtime e Nuxt 4 no mesmo projeto, com os "services" do `vercel.json`.

- `backend/`: API Spring Boot (`GET /api/hello?nome=...`), roda pelo `Dockerfile` e escuta na porta `PORT`.
- `frontend/`: Nuxt; a página inicial chama a API no servidor (SSR) e no navegador.
- `vercel.json`: `/api/(.*)` vai para o backend, o resto para o Nuxt.

Cada push na `main` publica em produção.
