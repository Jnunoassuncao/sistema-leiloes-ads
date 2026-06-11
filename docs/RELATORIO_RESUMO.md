# Resumo do Relatório — Projeto ADS

## Contexto

Este projeto corresponde à implementação final de um sistema de leilões online desenvolvido na unidade curricular de Análise e Desenho de Software.

O objetivo principal foi transformar o desenho produzido nas fases anteriores num protótipo funcional em Java, aplicando princípios de modelação orientada a objetos e separação de responsabilidades.

## Implementação

A solução está organizada em torno de entidades de domínio, catálogos e gestores:

- Entidades: `User`, `Artigo`, `Leilao`, `Licitacao`, `Venda` e `Reputacao`.
- Enumerações: `PapelUser`, `EstadoConta` e `EstadoLeilao`.
- Catálogos: `CatalogoUtilizadores` e `CatalogoLeiloes`.
- Gestores: `GestorUtilizadores` e `GestorLeiloes`.
- Serviços: `ServicoNotificacoes`.

## Casos de uso principais

- Criar utilizador.
- Criar leilão.
- Publicar/ativar leilão.
- Submeter licitações.
- Encerrar leilão.
- Arquivar leilão.
- Registar reputação.

## Testes

Foram criados testes JUnit para validar as regras de negócio principais, nomeadamente:

- dados válidos e inválidos;
- valores de licitação;
- reputações válidas e inválidas;
- alterações de estado do leilão;
- fluxo geral de encerramento e venda.

## Nota sobre a versão pública

O relatório PDF original foi removido do repositório público por conter nomes e números de aluno. Este resumo mantém apenas a informação técnica relevante para portefólio.
