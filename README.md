# Biblioteca

Aplicação de linha de comando para gerenciar livros, usuários, empréstimos e reservas de uma biblioteca.

## Requisitos

- Java 8 ou superior

## Executar

Compile os arquivos-fonte e execute o menu principal:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main1
```

No Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force out
javac -d out src\*.java
java -cp out Main1
```

Os registros serializados são gravados em `data/`, criada automaticamente durante o uso. Essa pasta é local e não deve ser versionada.

## Organização

- `src/`: código-fonte Java
- `out/`: arquivos compilados, gerados localmente
- `data/`: dados da aplicação, gerados localmente

O projeto também pode ser aberto diretamente no IntelliJ IDEA usando `src` como diretório de fontes.
