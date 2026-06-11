# Sistema de Leilões Online — Projeto ADS

Projeto académico desenvolvido no âmbito da unidade curricular de **Análise e Desenho de Software (ADS)**.

A aplicação implementa a camada de negócio de um sistema de leilões online, com foco na modelação orientada a objetos, gestão do ciclo de vida de leilões, validação de regras de negócio e testes automatizados.

> Projeto preparado para portefólio académico. O relatório original foi removido desta versão pública por conter dados pessoais dos elementos do grupo.

---

## Objetivos do projeto

- Implementar os principais casos de uso definidos nas fases de análise e desenho.
- Modelar entidades de domínio como utilizadores, artigos, leilões, licitações, vendas e reputações.
- Separar responsabilidades entre entidades, catálogos, gestores e serviços.
- Validar regras de negócio relacionadas com criação, publicação, licitação, encerramento e arquivamento de leilões.
- Criar testes automatizados com JUnit.

---

## Funcionalidades

- Registo e autenticação simples de utilizadores.
- Distinção entre papéis de utilizador: comprador e vendedor.
- Criação e validação de artigos.
- Criação, publicação, ativação, fecho e arquivo de leilões.
- Submissão de licitações com validação de valor mínimo e melhor licitação.
- Encerramento de leilões com criação de venda.
- Notificações simuladas para vendedor e comprador vencedor.
- Sistema simples de reputação.
- Testes unitários para regras de leilão, licitação, reputação e utilizadores.

---

## Tecnologias usadas

- **Java**
- **JUnit 4**
- **Maven**
- **Programação Orientada a Objetos**
- **UML / Unified Process**

---

## Estrutura do projeto

```txt
.
├── src/
│   ├── main/java/project/      # Código principal
│   └── test/java/tests/        # Testes JUnit
├── docs/                       # Resumo do relatório e documentação
├── examples/                   # Exemplos de input/output
├── out/                        # Pasta usada pela execução local
├── pom.xml                     # Configuração Maven
├── .gitignore
└── README.md
```

---

## Como executar

### 1. Pré-requisitos

- Java 17 ou superior
- Maven 3.8 ou superior

### 2. Correr os testes

```bash
mvn test
```

### 3. Executar a demonstração

```bash
mvn exec:java
```

A execução escreve um exemplo de resultado em:

```txt
out/output.txt
```

---

## Classes principais

- `User` — representa um utilizador do sistema.
- `Artigo` — representa um artigo que pode ser colocado em leilão.
- `Leilao` — representa o ciclo de vida de um leilão.
- `Licitacao` — representa uma licitação feita por um comprador.
- `Venda` — representa a venda final resultante de um leilão encerrado.
- `Reputacao` — representa a avaliação/reputação de um utilizador.
- `CatalogoUtilizadores` — armazena e procura utilizadores em memória.
- `CatalogoLeiloes` — armazena e consulta leilões em memória.
- `GestorUtilizadores` — coordena operações relacionadas com utilizadores.
- `GestorLeiloes` — coordena operações relacionadas com leilões.
- `ServicoNotificacoes` — simula notificações enviadas aos intervenientes.

---

## Testes

O projeto inclui testes JUnit para validar:

- criação de utilizadores;
- validação de dados;
- regras de licitação;
- estados do leilão;
- reputações válidas e inválidas;
- encerramento de leilões e geração de vendas.

Para correr:

```bash
mvn test
```

---

## Nota académica

Este projeto foi desenvolvido em grupo no contexto académico da unidade curricular de ADS. A versão pública foi reorganizada para portefólio, mantendo o código-fonte, os testes e a documentação essencial, mas removendo ficheiros gerados, metadados do IDE e informação pessoal.
