# 📚 LiterAlura

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java" />
  <img src="https://img.shields.io/badge/Spring Boot-4.0.3-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql" />
  <img src="https://img.shields.io/badge/Jackson-2.16-yellow?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge" />
</p>

> Projeto desenvolvido como parte do **Challenge Oracle Next Education (ONE)** em parceria com a **Alura**. O LiterAlura é um catálogo de livros interativo via terminal que consome a API Gutendex para buscar e armazenar informações sobre livros e autores.

---

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias](#-tecnologias)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Como Executar](#-como-executar)
- [Menu da Aplicação](#-menu-da-aplicação)
- [Autor](#-autor)

---

## 💡 Sobre o Projeto

O **LiterAlura** é uma aplicação de linha de comando (CLI) que permite ao usuário buscar livros pelo título consumindo a **API Gutendex** — um catálogo com mais de 70 mil livros do Project Gutenberg. Os livros e autores encontrados são salvos em um banco de dados **PostgreSQL** para consultas futuras.

---

## ✅ Funcionalidades

- [x] Buscar livro por título na API Gutendex
- [x] Salvar livro e autor no banco de dados
- [x] Listar todos os livros registrados
- [x] Listar todos os autores registrados
- [x] Listar autores vivos em determinado ano
- [x] Listar livros por idioma (português)
- [x] Exibir quantidade de livros por idioma
- [x] Evitar duplicatas de livros e autores
- [x] Tratamento de erros e entradas inválidas

---

## 🛠 Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 17 |
| Spring Boot | 4.0.3 |
| Spring Data JPA | 4.0.3 |
| PostgreSQL | 16 |
| Jackson Databind | 2.16.0 |
| Maven | 4+ |
| API Gutendex | - |

---

## 📁 Estrutura do Projeto

```
src/main/java/com/literalura/literalura/
│
├── dto/
│   ├── DadosAutor.java
│   ├── DadosLivro.java
│   └── DadosResposta.java
│
├── model/
│   ├── Autor.java
│   └── Livro.java
│
├── principal/
│   └── Principal.java
│
├── repository/
│   ├── AutorRepository.java
│   └── LivroRepository.java
│
├── service/
│   ├── ConsumoApi.java
│   └── ConverteDados.java
│
└── LiteraluraApplication.java
```

---

## 🚀 Como Executar

### Pré-requisitos

- Java 17+
- Maven 4+
- PostgreSQL 16+

### Passo a passo

**1. Clone o repositório**
```bash
git clone https://github.com/seu-usuario/literalura.git
cd literalura
```

**2. Crie o banco de dados**

Abra o PostgreSQL e execute:
```sql
CREATE DATABASE literalura;
```

**3. Configure o banco de dados**

No arquivo `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=sua_senha
```

**4. Execute o projeto**
```bash
mvn spring-boot:run
```

O menu será exibido automaticamente no terminal!

---

## 🖥 Menu da Aplicação

```
=============================
🔖 BEM-VINDO AO LITERALURA
=============================
1 - Buscar livro por título
2 - Listar livros registrados
3 - Listar autores registrados
4 - Listar autores vivos em determinado ano
5 - Listar livros em português
6 - Exibir quantidade de livros por idioma
0 - Sair
=============================
```

### Exemplo de uso

**Buscando um livro:**
```
Digite o título do livro que deseja buscar:
> Dom Casmurro

✅ Livro salvo com sucesso!
--- Livro ---
Título: Dom Casmurro
Autor: Machado de Assis
Idioma: pt
Número de Downloads: 3500
```

**Listando autores vivos em um ano:**
```
Digite o ano para verificar autores vivos:
> 1899

✍️ Autores vivos em 1899:
--- Autor ---
Nome: Machado de Assis
Ano de Nascimento: 1839
Ano de Falecimento: 1908
```

---

## 👨‍💻 Autor

Desenvolvido com 💙 durante o **Challenge Oracle Next Education (ONE) - Alura**

[![GitHub](https://img.shields.io/badge/GitHub-Matheus--emanuel-black?style=for-the-badge&logo=github)](https://github.com/matheusefs/)

---

<p align="center">
  Feito com 💙 e muito ☕
</p>
