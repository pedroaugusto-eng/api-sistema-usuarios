# 🛡️ Sistema de Gerenciamento de Usuários (API REST)

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)](https://www.postgresql.org/)
[![JWT](https://img.shields.io/badge/JWT-Autenticação-black.svg)](https://jwt.io/)

Uma API RESTful completa e segura para gerenciamento e autenticação de usuários. Este projeto foi desenvolvido para aplicar conceitos avançados de back-end, incluindo criptografia de senhas, geração de tokens JWT e deploy em nuvem utilizando Docker.

🔗 **Acesse a API em Produção (Swagger):** [https://api-sistema-usuarios.onrender.com/swagger-ui/index.html
]
*(Nota: Como está hospedado em um plano gratuito, a primeira requisição pode levar cerca de 50 segundos para "acordar" o servidor).*

---

## 🚀 Tecnologias Utilizadas

**Back-end:**
* **Java 21**
* **Spring Boot 3** (Web, Data JPA, Security, Validation)
* **Spring Security & Autenticação JWT** (Auth0)
* **PostgreSQL** (Banco de Dados Relacional)
* **Lombok** (Redução de boilerplate)
* **Springdoc OpenAPI (Swagger)** (Documentação automática)

**Infraestrutura & Deploy:**
* **Docker** (Conteinerização via Dockerfile)
* **Render** (Hospedagem na nuvem)
* **Git & GitHub** (Versionamento)

**Front-end (Integração):**
* HTML5, CSS3 e Vanilla JavaScript (Consumo de API via `fetch` e manipulação de `localStorage` para os tokens).

---

## ⚙️ Funcionalidades

- [x] **Cadastro de Usuário:** Endpoint público para registro, salvando a senha criptografada com algoritmo BCrypt.
- [x] **Autenticação (Login):** Validação de credenciais e devolução de Token JWT com tempo de expiração de 2 horas.
- [x] **Proteção de Rotas:** Filtro de segurança customizado (`SecurityFilter`) que intercepta as requisições, extrai o cabeçalho `Authorization` e valida a assinatura do token.
- [x] **Listagem Restrita:** Endpoint protegido (`GET /usuarios`) que só retorna dados mediante a apresentação de um Token JWT válido.
- [x] **Configuração CORS:** API habilitada para receber requisições de clientes web (Front-end).

---

## 📚 Documentação da API (Endpoints)

A documentação interativa completa pode ser acessada via Swagger UI na rota `/swagger-ui.html`. 

Resumo das rotas principais:

| Método | Endpoint | Descrição | Autenticação |
|---|---|---|---|
| `POST` | `/usuarios` | Cria um novo usuário | ❌ Pública |
| `POST` | `/login` | Autentica e retorna o JWT | ❌ Pública |
| `GET` | `/usuarios` | Retorna todos os usuários | 🔒 Bearer Token |

---

## 🛠️ Como rodar o projeto localmente

1. Clone este repositório:
```bash
git clone [https://github.com/pedroaugusto-eng/api-sistema-usuarios.git](https://github.com/pedroaugusto-eng/api-sistema-usuarios.git)
