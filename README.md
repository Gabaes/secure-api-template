# 🛡️ Spring Boot Security & Auth Boilerplate (PoC)

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3+-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens)
![Swagger](https://img.shields.io/badge/-Swagger-%23Clojure?style=for-the-badge&logo=swagger&logoColor=white)

## 📌 Sobre o Projeto

Este repositório é uma **Prova de Conceito (PoC)** e um **Template Base (Boilerplate)** focado na construção de uma infraestrutura robusta de autenticação e gestão de usuários para aplicações Back-end. 

O objetivo deste projeto é fornecer um alicerce seguro e arquiteturalmente limpo para o início de novos sistemas, demonstrando o domínio de padrões de projeto, segurança web e boas práticas do ecossistema Spring, sem estar amarrado a uma regra de negócio específica.

## 🎯 Objetivo de Aprendizado

Este projeto foi desenvolvido como um marco na minha jornada de especialização em Back-end com Java e Spring Boot. O foco principal foi transcender a criação básica de APIs REST e mergulhar em tópicos fundamentais de segurança corporativa e arquitetura de software.

Através desta PoC, busquei desmistificar a "mágica" dos frameworks, consolidando na prática conceitos avançados como:
* **Inversão de Controle (IoC) e Injeção de Dependências.**
* **Interceptação e proteção de tráfego HTTP via Filtros Customizados.**
* **Implementação real do fluxo Stateless com JWT (fabricação, assinatura digital e validação).**

Este repositório reflete a minha evolução técnica, consolidando uma base segura e escalável que servirá de alicerce para os meus futuros projetos e aplicações completas.

## 🏗️ Destaques Arquiteturais e Técnicos

* **Segurança e Autenticação (Stateless):** Implementação completa de Spring Security com emissão e validação de Tokens JWT (JSON Web Token) utilizando a biblioteca Auth0.
* **Gestão de Usuários:** Endpoints completos para registro, detalhamento e inativação de contas de usuário.
* **Proteção de Dados:** Criptografia de senhas no banco de dados utilizando o algoritmo de hash estrutural **BCrypt**.
* **Clean Architecture & Padrão DTO:** Separação estrita entre as Entidades de Domínio (Model) e os objetos expostos na API (Data Transfer Objects), evitando vazamento de dados sensíveis da conta.
* **Tratamento Global de Exceções:** Uso de `@RestControllerAdvice` para capturar falhas de validação, retornando payloads JSON padronizados, limpos e amigáveis para o Front-end.
* **Exclusão Lógica (Soft Delete):** Inativação de usuários no banco de dados em vez de deleção física, bloqueando automaticamente o acesso de contas inativadas via Spring Security.
* **Documentação Viva:** Integração com SpringDoc OpenAPI (Swagger) para documentação automática dos endpoints, incluindo suporte a testes autenticados com o token JWT diretamente pela interface gráfica.

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java
* **Framework:** Spring Boot (Web, Data JPA, Security, Validation)
* **Banco de Dados:** PostgreSQL
* **Autenticação:** JWT (Auth0)
* **Documentação:** SpringDoc OpenAPI 3 (Swagger UI)

## 🚀 Como Executar o Projeto Localmente

### Pré-requisitos
* Java JDK 17 ou superior.
* Maven.
* PostgreSQL rodando localmente (na porta padrão 5432) com um banco de dados criado.

### Variáveis de Ambiente Necessárias
Para garantir a segurança, o projeto não possui credenciais hardcoded. Antes de rodar, configure as seguintes variáveis de ambiente na sua IDE ou sistema operacional:

```env
DB_PASSWORD=sua_senha_do_postgres
JWT_SECRET=sua_palavra_secreta_para_assinatura_do_token
```

### Passos para rodar
1. Clone o repositório:
   ```bash
   git clone https://github.com/Gabaes/secure-api-template.git
   ```
2. O Hibernate (`spring.jpa.hibernate.ddl-auto=update`) criará as tabelas de usuário automaticamente na primeira execução.
3. Inicie a aplicação via Maven ou pela sua IDE.
4. Acesse a documentação do Swagger para testar a criação de conta e o login:
   `http://localhost:8080/swagger-ui.html`
