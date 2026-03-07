# 💬 API Forum Hub
> API REST desenvolvida com **Spring Boot** para gerenciamento de tópicos de um fórum.

### 🚀 Sobre o projeto
O projeto foi desenvolvido como resolução do desafio da formação em back-end da ONE com a Alura e permite criação, listagem, atualização e exclusão de tópicos, com autenticação baseada em JWT e controle de permissões para garantir que apenas o autor possa editar ou excluir seu próprio tópico.


### ⚙️ Funcionalidades

- Autenticação com JWT
- CRUD de tópicos
- Restrição de edição e exclusão apenas ao autor
- Validação de duplicidade de tópicos
- Documentação com Swagger
<hr>

### 🤖 Tecnologias

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/spring_boot-%236DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/spring_security-%236DB33F.svg?style=for-the-badge&logo=springsecurity&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)

![MySQL](https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white)
![Flyway](https://img.shields.io/badge/flyway-CC0200?style=for-the-badge&logo=flyway&logoColor=white)

![Maven](https://img.shields.io/badge/maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
<hr>
  
### 📍 Endpoints principais

| Método | Endpoint | Descrição |
|------|------|------|
POST | /login | autenticação
POST | /topicos | criar tópico
GET | /topicos | listar tópicos
GET | /topicos/{id} | detalhar tópico
PUT | /topicos/{id} | atualizar tópico
DELETE | /topicos/{id} | deletar tópico

<hr>

#### 👩🏽‍💻 Desenvolvido por Rafaela
Projeto educacional para fins de aprendizado.
