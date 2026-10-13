# app-web — Aplicação Web Java com Cadastro e Login

Aplicação web genérica com **cadastro de usuário** e **autenticação (login/senha)**, desenvolvida para aprender o ecossistema Java moderno vindo do PHP.

---

## 1. Requisitos de ambiente (Windows)

| Ferramenta | Versão | Para que serve | Instalação |
|---|---|---|---|
| Windows Terminal + winget | nativo do Windows 10/11 | Instalar programas pela linha de comando | já vem no Windows |
| Git for Windows (Git Bash) | mais recente | Controle de versão + terminal Bash no Windows | `winget install --id Git.Git -e --source winget` |
| JDK (Eclipse Temurin) | 25 (LTS) | Compilar e executar Java | `winget install EclipseAdoptium.Temurin.25.JDK --source winget` |
| WSL 2 | mais recente | Requisito do Docker Desktop | `wsl --install` (como administrador) |
| Docker Desktop | mais recente | Rodar o PostgreSQL em container | `winget install Docker.DockerDesktop` |
| IntelliJ IDEA Community | mais recente | IDE (opcional) | `winget install JetBrains.IntelliJIDEA.Community` |
| DBeaver Community | mais recente | Cliente gráfico do banco de dados | `winget install dbeaver.dbeaver --source winget` |

### Banco de dados (PostgreSQL 18.6 no Docker)
Criado uma única vez:

```bash
MSYS_NO_PATHCONV=1 docker run --name pg-app \
  -e POSTGRES_USER=app -e POSTGRES_PASSWORD=app -e POSTGRES_DB=appdb \
  -p 5432:5432 -v pg-app-data:/var/lib/postgresql -d postgres:18
```

| Parâmetro | Valor |
|---|---|
| Host | localhost |
| Porta | 5432 |
| Banco | appdb |
| Usuário / Senha | app / app |
| Volume (persistência) | pg-app-data |

> `MSYS_NO_PATHCONV=1` impede o Git Bash de converter `/var/lib/...` em caminho do Windows.

> Todos os comandos do projeto são executados no **Git Bash**.

### Configuração do Java no Git Bash
Caso exista outro Java na máquina (ex.: Java 8 da Oracle), o Java 25 precisa ficar na frente do PATH. Adicionado ao `~/.bashrc`:

```bash
export JAVA_HOME="$(ls -d "/c/Program Files/Eclipse Adoptium"/jdk-25* | head -1)"
export PATH="$JAVA_HOME/bin:$PATH"
```

Verificação: `java -version` e `javac -version` → **25.0.4.1** (Temurin LTS).

---

## 2. Stack tecnológica

| Camada | Tecnologia | Equivalente no PHP |
|---|---|---|
| Linguagem | Java 25 | PHP 8.x |
| Framework | Spring Boot 4.x / Spring Framework 7 | Laravel / Symfony |
| Build e dependências | Maven (via `mvnw`) | Composer |
| Templates | Thymeleaf | Blade / Twig |
| ORM | Spring Data JPA (Hibernate) | Eloquent / Doctrine |
| Migrations | Flyway | Migrations do Laravel |
| Segurança | Spring Security + BCrypt | Auth do Laravel / `password_hash()` |
| Banco de dados | PostgreSQL 18 (Docker) | MySQL / PostgreSQL |
| Servidor | Tomcat embutido | Apache/Nginx + PHP-FPM |
| Testes | JUnit 5 + Mockito + Testcontainers | PHPUnit / Pest + Mockery |

### Dependências do Spring Initializr
`web`, `thymeleaf`, `security`, `data-jpa`, `postgresql`, `validation`, `flyway`, `devtools`

---

## 3. Requisitos funcionais

| ID | Requisito | Status |
|---|---|---|
| RF01 | O sistema deve permitir o cadastro de usuário (nome, e-mail, senha) | Implementado |
| RF02 | O sistema deve permitir login com e-mail e senha | Implementado |
| RF03 | O sistema deve permitir logout | Implementado |
| RF04 | Apenas usuários autenticados acessam a área restrita | Implementado |

## 4. Requisitos não funcionais

| ID | Requisito | Status |
|---|---|---|
| RNF01 | Senhas armazenadas com hash BCrypt (nunca em texto puro) | Implementado |
| RNF02 | E-mail do usuário deve ser único | Implementado (constraint UNIQUE) |
| RNF03 | Validação dos dados do formulário no servidor | Implementado (Bean Validation) |
| RNF04 | Estrutura do banco versionada por migrations (Flyway) | Implementado |

---

## 5. Histórico de desenvolvimento

| Etapa | Descrição | Status |
|---|---|---|
| 0 | Instalação do Git Bash (Git 2.55) e configuração do Git | Concluída |
| 1 | Ambiente (JDK 25, Docker, PostgreSQL 18, DBeaver) e geração do projeto | Concluída |
| 2 | Entidade `Usuario` + migration | Concluída |
| 3 | Cadastro de usuário | Concluída |
| 4 | Login/logout com Spring Security | Concluída |
| 5 | Testes automatizados (JUnit 5, Mockito, Testcontainers) | Concluída |
| 6 | Aplicação em Docker (Dockerfile + Docker Compose) | Concluída |

---

## 6. Como executar

```bash
# subir o banco
docker start pg-app

# rodar a aplicação
./mvnw spring-boot:run
```

Acesse: http://localhost:8080

### Rodar tudo com Docker Compose (app + banco)

```bash
docker compose up --build -d   # sobe
docker compose logs -f app     # acompanha o log
docker compose down            # para
```

Acesse: http://localhost:8081

> A porta é publicada só no IPv4 (`127.0.0.1:8081:8080`): no Windows, o encaminhamento IPv6 do Docker Desktop pode travar o navegador.

### Rodar os testes

```bash
./mvnw test   # requer o Docker Desktop aberto (Testcontainers)
```
