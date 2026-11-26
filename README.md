# 🇧🇷 Rumo à Farda

**Plataforma de preparação para concursos públicos da área de segurança pública brasileira.**

O Rumo à Farda é um projeto em desenvolvimento que busca oferecer aos candidatos uma plataforma de estudos com questões, simulados, acompanhamento de desempenho e explicações didáticas.

## 🎯 Objetivo

Desenvolver uma solução nacional de preparação para concursos de:

- Polícia Militar (PM)
- Polícia Civil (PC)
- Corpo de Bombeiros Militar (CBM)
- Polícia Penal
- Polícia Federal (PF)
- Polícia Rodoviária Federal (PRF)

A plataforma terá suporte a concursos de diferentes estados brasileiros.

## 🛠️ Tecnologias

### Backend
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Hibernate
- PostgreSQL
- Maven

### Interface
- FlutterFlow (projeto de interface em desenvolvimento)

## 🚀 Funcionalidades planejadas

- Cadastro e autenticação de usuários.
- Consulta de concursos por instituição e estado.
- Organização de disciplinas e questões.
- Questões com alternativas de A a E.
- Simulados com controle de tempo.
- Acompanhamento de desempenho.
- Revisão de questões erradas.
- Explicações detalhadas sobre alternativas corretas e incorretas.

## 🏗️ Estado atual do projeto

O backend está em fase inicial de desenvolvimento.

- [x] Estrutura inicial do projeto Spring Boot.
- [x] Configuração do PostgreSQL.
- [x] Configuração de variáveis de ambiente.
- [x] Compilação e inicialização local.
- [ ] Implementação dos endpoints REST.
- [ ] Autenticação e autorização com JWT.
- [ ] Modelagem das entidades e relacionamentos.
- [ ] Integração com FlutterFlow.
- [ ] Implementação dos simulados e desempenho.

## ⚙️ Configuração local

### Requisitos

- JDK 21
- PostgreSQL
- Git

### Variáveis de ambiente

Configure as seguintes variáveis no ambiente local:

| Variável | Descrição |
|---|---|
| `DB_URL` | URL JDBC do PostgreSQL |
| `DB_USER` | Usuário do banco |
| `DB_PASSWORD` | Senha do banco |

Não compartilhe credenciais, senhas ou arquivos de ambiente no repositório.

### Executar o projeto

No Windows PowerShell:

```powershell
.\mvnw.cmd clean compile
.\mvnw.cmd spring-boot:run
```

A aplicação inicia localmente na porta `8080`.

## 🔐 Segurança

As credenciais e configurações sensíveis devem ser fornecidas por variáveis de ambiente. Informações privadas não devem ser armazenadas no código-fonte ou publicadas no GitHub.

## 🌎 English

**Rumo à Farda** is a Brazilian public security exam preparation platform under development.

The project aims to provide a nationwide study experience with questions, mock exams, performance tracking and detailed educational explanations.

### Main technologies

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven
- FlutterFlow

### Project status

The backend is in its initial development stage. REST APIs, authentication, database entities and frontend integration are planned for upcoming development milestones.

---

**Projeto independente e em desenvolvimento.**