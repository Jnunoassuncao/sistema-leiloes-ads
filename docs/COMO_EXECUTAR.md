# Como executar o projeto

## Com Maven

```bash
mvn test
mvn exec:java
```

## Manualmente com javac

```bash
mkdir -p build out
javac -encoding UTF-8 -d build src/main/java/project/*.java
java -cp build project.RunProject
```

No Windows PowerShell, caso não tenhas o comando `mkdir -p`, cria as pastas manualmente ou usa:

```powershell
New-Item -ItemType Directory -Force build, out
javac -encoding UTF-8 -d build src/main/java/project/*.java
java -cp build project.RunProject
```
