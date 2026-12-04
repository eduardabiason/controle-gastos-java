# Controle de Gastos em Java

Trabalho prático de Orientação por Objetos (Turma 1) — UnB.
Aplicação de console em Java para registrar receitas e despesas de uma conta pessoal, manter o saldo atualizado sem ficar negativo e imprimir o extrato.

## Integrantes (Grupo X)

- Bruno Stefanni De Lima Peres - 251039451
- Eduarda Biason Almeida - 252022940
- Tiago Lopes Côrtes - 252004227

## Requisitos

- JDK 21 (ou superior), com `javac` e `java` funcionando no terminal.
- Não usa bibliotecas externas, apenas a biblioteca padrão do Java.

## Organização dos pacotes

- `src/controlegastos/app`: classe `Main` com o roteiro de testes do enunciado.
- `src/controlegastos/modelo`: `Transacao`, `Receita`, `Despesa`, `Categoria`, `TipoTransacao` e `Titular`.
- `src/controlegastos/excecoes`: `ControleGastosException` e as exceções específicas do sistema.
- `src/controlegastos/servico`: interfaces (`RegistroTransacoes`, `Imprimivel`), `Conta`, `Validador`, `Extrato`, `Formatador` e `Repositorio`.

## Como compilar e executar

Abra o terminal na pasta raiz do projeto (onde está a pasta `src`).

### Windows (Prompt de Comando / CMD)

```cmd
mkdir out
dir /s /b src\*.java > fontes.txt
javac -encoding UTF-8 -d out @fontes.txt
del fontes.txt
java -cp out controlegastos.app.Main
```

### Linux, macOS ou Git Bash

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out controlegastos.app.Main
```

## O que o programa faz ao rodar

A classe `Main` executa o roteiro pedido no enunciado na conta de Maria Souza:

1. Insere as 5 transações válidas (seção 4.1) e imprime o extrato (saldo R$ 3.349,60).
2. Atualiza a transação 3 para R$ 700,00, remove a 4 e imprime o extrato com os IDs mantidos (`1, 2, 3, 5`) e saldo R$ 2.499,60.
3. Testa todas as situações de exceção (E1 a E7, mais o teste E8 de ID inexistente) dentro de `try/catch`, confere se o saldo continuou em R$ 2.499,60 e exibe o resumo da conta (quantidade, total e média de receitas e despesas).
