<div align="center">

# 📚 Sistema de Biblioteca

Aplicação de console em Java para organizar o catálogo, usuários, empréstimos e reservas de uma biblioteca.

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)
![H2](https://img.shields.io/badge/Banco-H2-1E88E5)
![JUnit](https://img.shields.io/badge/Testes-JUnit%205-25A162?logo=junit5&logoColor=white)

</div>

## ✨ Recursos

- Cadastro e consulta de livros com autor, editora, edição, área, ano e número de páginas.
- Cadastro e login de estudantes, professores e funcionários com senhas protegidas por PBKDF2.
- Empréstimos com prazo de devolução de 14 dias e registro de devolução.
- Reservas de livros que estejam emprestados.
- Consulta de empréstimos e reservas por usuário ou pela equipe.
- Validação de dados e bloqueio de empréstimos para livros indisponíveis.
- IDs gerados pelo banco e relações entre livros, usuários, empréstimos e reservas.

## 🗄️ Banco de dados e privacidade

O sistema usa H2 em modo embutido. O banco é criado em `data/biblioteca.mv.db`; não é necessário instalar ou iniciar um servidor separado. A pasta `data/`, os arquivos do banco, `.env` e arquivos de chaves/certificados estão excluídos do Git. Não coloque dados pessoais ou senhas reais no código nem em arquivos versionados.

Os arquivos serializados `.ser` da versão anterior não são importados automaticamente. Faça uma cópia dos dados antigos antes de trocar de versão e recadastre os registros no sistema novo.

A área da equipe exige a variável `BIBLIOTECA_STAFF_PASSWORD`. Sem ela, as funções de cadastro e administração ficam desativadas.

PowerShell:

```powershell
$env:BIBLIOTECA_STAFF_PASSWORD = "defina-uma-senha-forte"
```

Linux/macOS:

```bash
export BIBLIOTECA_STAFF_PASSWORD='defina-uma-senha-forte'
```

## 🧱 Organização

O código separa menus, regras de negócio, modelos e persistência:

```text
src/main/java/br/edu/biblioteca/
├── cli/          # menus e entrada/saída do terminal
├── model/        # livros, usuários, empréstimos, reservas e obras
├── repository/   # contratos e persistência H2
├── service/      # validações e regras da biblioteca
└── Main.java     # inicialização da aplicação

src/test/java/br/edu/biblioteca/
├── repository/   # testes de persistência H2
└── service/      # testes de cadastro, login, empréstimo, devolução e reserva
```

**Tecnologias:** Java 17, Maven, H2, JDBC e JUnit 5.

## 🚀 Como executar

Requisitos: JDK 17 ou superior e Maven 3.9 ou superior.

Na raiz do projeto:

```bash
mvn clean package
java -jar target/sistema-biblioteca-1.0.0.jar
```

Para armazenar o banco em outro diretório, informe o diretório como argumento:

```bash
java -jar target/sistema-biblioteca-1.0.0.jar ./dados
```

## 🧪 Testes

```bash
mvn test
```

Os testes cobrem validação e autenticação de usuários, persistência, disponibilidade dos livros, empréstimos, devoluções e reservas.
