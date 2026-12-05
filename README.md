# Controle de Gastos em Java

Trabalho prático da disciplina de Orientação por Objetos (Turma 1) — Universidade de Brasília (UnB), Faculdade do Gama.

O projeto consiste em uma aplicação de console desenvolvida em Java para auxiliar no controle financeiro pessoal, permitindo o registro de receitas e despesas, a classificação das transações por categoria, o acompanhamento do saldo e a emissão de extratos.

O desenvolvimento tem como objetivo aplicar os conceitos de orientação a objetos estudados na disciplina.

## Integrantes

Grupo nº ___

- Bruno Stefanni De Lima Peres — 251039451
- Eduarda Biason de Almeida — 252022940
- Tiago Lopes Cortes — 252004227

## Funcionalidades

- Registro de receitas e despesas.
- Geração automática de identificadores únicos e sequenciais.
- Classificação das transações por categoria.
- Atualização e remoção de transações.
- Consulta e atualização do saldo da conta.
- Validação das informações das transações.
- Impedimento de operações que deixariam o saldo negativo.
- Emissão de extrato com saldo acumulado e saldo final.
- Tratamento de exceções sem interromper a execução do roteiro de demonstração.

### Funcionalidades complementares

- Extrato filtrado por categoria.
- Extrato filtrado por intervalo de datas.
- Resumo financeiro com quantidade, total e média de receitas e despesas.

### Recursos adicionais

- Repositório genérico para adicionar, remover, buscar e listar transações, com segurança de tipos em tempo de compilação.

## Tecnologias e requisitos

- Java — JDK 17 ou superior.
- Biblioteca padrão do Java.
- Git (opcional, para clonar o repositório).
- Terminal de linha de comando.

O projeto não utiliza frameworks, bancos de dados ou bibliotecas externas e não depende de uma IDE específica.

### Configuração do Java

Instale o JDK 17 ou superior utilizando uma das distribuições disponíveis:

- [Eclipse Temurin](https://adoptium.net/)
- [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)

Após a instalação, certifique-se de que os executáveis `java` e `javac` estejam disponíveis no terminal.

Verifique a instalação executando os comandos abaixo individualmente:

```bash
java -version
javac -version
```

Ambos os comandos devem apresentar a versão 17 ou superior do Java.

Caso os comandos não sejam reconhecidos no Windows, configure a variável de ambiente `JAVA_HOME` com o caminho de instalação do JDK e adicione `%JAVA_HOME%\bin` à variável `Path`.

Após a configuração, reinicie o terminal e execute novamente os comandos de verificação.

### Configuração para múltiplas versões do Java

Caso existam múltiplas versões do Java instaladas no computador, certifique-se de que o JDK 17 (ou superior) tenha prioridade na variável de ambiente `Path`.

Para ajustar temporariamente o PATH, utilize o comando correspondente ao terminal:

**Windows — PowerShell:**

```powershell
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

**Windows — Prompt de Comando (CMD):**

```cmd
set "PATH=%JAVA_HOME%\bin;%PATH%"
```

**Git Bash (Windows):**

```bash
export PATH="$(cygpath -u "$JAVA_HOME")/bin:$PATH"
```

**Linux ou macOS:**

```bash
export PATH="$JAVA_HOME/bin:$PATH"
```

Esses comandos pressupõem que a variável `JAVA_HOME` esteja configurada corretamente para o diretório de instalação do JDK desejado.

As alterações realizadas por esses comandos são válidas somente para a sessão atual do terminal.

Após o ajuste, verifique novamente as versões, executando um comando por vez:

```bash
java -version
javac -version
```

## Como obter o projeto

Extraia o arquivo ZIP disponibilizado pelo grupo em uma pasta local.

Opcionalmente, o código também está disponível no repositório do grupo:

```bash
git clone -b main https://github.com/eduardabiason/controle-gastos-java.git
cd controle-gastos-java
```

## Como compilar e executar

Abra o terminal na pasta raiz do projeto, onde está localizada a pasta `src`.

Escolha as instruções correspondentes ao terminal utilizado.

Execute os comandos individualmente, pressionando Enter após cada comando.

### Windows — PowerShell

Compile o projeto:

```powershell
New-Item -ItemType Directory -Force out
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
```

Execute o programa:

```powershell
java -Dfile.encoding=UTF-8 -cp out controlegastos.app.Main
```

### Windows — Prompt de Comando (CMD)

Para utilizar os comandos abaixo, mantenha o projeto em um caminho sem espaços no nome das pastas. Caso contrário, utilize as instruções do PowerShell.

Crie a pasta de saída:

```cmd
if not exist out mkdir out
```

Gere uma lista temporária contendo os arquivos Java do projeto:

```cmd
dir /s /b src\*.java > fontes.txt
```

Compile o projeto:

```cmd
javac --release 17 -encoding UTF-8 -d out @fontes.txt
```

Após a compilação bem-sucedida, exclua o arquivo temporário:

```cmd
del fontes.txt
```

Execute o programa:

```cmd
java -Dfile.encoding=UTF-8 -cp out controlegastos.app.Main
```

### Linux, macOS ou Git Bash

Compile o projeto:

```bash
mkdir -p out
find src -name "*.java" -print0 | xargs -0 javac --release 17 -encoding UTF-8 -d out
```

Execute o programa:

```bash
java -cp out controlegastos.app.Main
```

### Observações sobre a compilação e a execução

- A pasta `out` armazena os arquivos compilados.
- A opção `--release 17` estabelece a compatibilidade com Java 17, que também funciona em versões superiores.
- A opção `-encoding UTF-8` define a codificação dos arquivos-fonte.
- Se os acentos aparecerem quebrados no console do Windows, execute `chcp 65001` antes do programa (além da opção `-Dfile.encoding=UTF-8` já usada nos comandos acima).
- Não é necessário utilizar uma IDE para compilar ou executar o sistema.
- Caso a compilação apresente erros, verifique a versão do Java e a pasta em que o terminal está aberto antes de executar o programa.

## Organização do projeto

```text
controle-gastos-java/
├── src/
│   └── controlegastos/
│       ├── app/
│       ├── modelo/
│       ├── excecoes/
│       └── servico/
├── docs/
│   ├── relatorio/
│   │   └── relatorio.pdf
│   └── uml/
│       ├── diagrama.md
│       └── diagrama.pdf
└── README.md
```

### Responsabilidades dos pacotes

| Pacote | Responsabilidade |
| --- | --- |
| `controlegastos.app` | Classe principal e roteiro de demonstração do sistema. |
| `controlegastos.modelo` | Classes e enumerações que representam o domínio financeiro. |
| `controlegastos.excecoes` | Exceções personalizadas relacionadas às regras de negócio. |
| `controlegastos.servico` | Operações da conta, validações, extratos, formatação, interfaces e repositório. |

### Principais classes e interfaces

| Classe ou interface | Responsabilidade |
| --- | --- |
| `Main` | Executar o roteiro de demonstração e os cenários de exceção previstos no enunciado. |
| `Transacao` | Classe abstrata e imutável que reúne os atributos e comportamentos comuns das transações. |
| `Receita` | Representar transações que aumentam o saldo da conta. |
| `Despesa` | Representar transações que reduzem o saldo da conta. |
| `Titular` | Representar o titular da conta. |
| `Categoria` | Definir as categorias disponíveis para classificação das transações. |
| `TipoTransacao` | Representar os tipos de transação. |
| `Conta` | Gerenciar as transações e o saldo, respeitando as regras de negócio. |
| `Extrato` | Gerar extratos completos ou filtrados. |
| `Repositorio` | Disponibilizar operações genéricas de armazenamento e consulta de transações. |
| `Validador` | Validar as informações das transações. |
| `Formatador` | Padronizar a apresentação dos valores monetários. |
| `RegistroTransacoes` | Definir o contrato das operações relacionadas às transações. |
| `Imprimivel` | Definir o contrato das operações de impressão. |
| `ControleGastosException` | Representar a classe-base da hierarquia de exceções do sistema. |

## Conceitos de orientação a objetos

O projeto aplica os conceitos de orientação a objetos estudados na disciplina. O mapa detalhado, com o trecho de código de cada conceito, está no relatório.

| Conceito | Aplicação |
| --- | --- |
| Classes e objetos | Representação de transações, receitas, despesas, contas e titulares, com construtores sobrecarregados (com e sem data) em `Transacao`, `Receita` e `Despesa`. |
| Encapsulamento | Organização em pacotes, interfaces (`RegistroTransacoes` e `Imprimivel`), modificadores de acesso (`private`, `protected`, pacote e `public`) e elementos estáticos (`proximoId`, `Validador`, `Formatador`) e de instância. Os atributos de `Transacao` são `protected final`: as transações são imutáveis e só a `Conta` decide quando uma delas é substituída. |
| Herança simples | Especialização de `Transacao` nas classes `Receita` e `Despesa`, com uso de `protected` e `super`, além da hierarquia de exceções. |
| Polimorfismo por sobrescrita | Implementações de `getEfeito()`, `getTipo()` e `copiarComId()` nas classes `Receita` e `Despesa`, e sobrescrita de `toString()` em `Transacao` e `Categoria`. |
| Polimorfismo por sobrecarga | Métodos `imprimir()` com diferentes parâmetros na classe `Extrato`, permitindo a emissão de extratos completos ou filtrados, e construtores com diferentes parâmetros nas transações. |
| Polimorfismo por coerção | Conversão implícita de `int` para `double` (por exemplo, o valor 40 passado ao construtor de `Despesa` no `Main`) e de `int` para `long` (comparação de identificadores em `Conta`), além da conversão explícita de referências do tipo `Transacao` para `Despesa`, após verificação com `instanceof`, no `Main`. |
| Polimorfismo por inclusão | Tratamento uniforme de receitas e despesas por referências do tipo `Transacao`, com execução do comportamento correspondente ao objeto concreto. |
| Polimorfismo paramétrico | Classe genérica `Repositorio<T extends Transacao>`, utilizada no `Main` como `Repositorio<Despesa>`, permitindo trabalhar com diferentes tipos de transações com segurança de tipos. |
| Exceções | Validação das regras de negócio por meio de exceções personalizadas e tratamento de operações inválidas. |

## Regras de negócio

- Cada transação possui um identificador único e sequencial, gerado automaticamente.
- Os identificadores das transações existentes são preservados durante atualizações e remoções, e não são reaproveitados após uma remoção.
- As transações são imutáveis. A atualização substitui o objeto na mesma posição da lista, mantendo o identificador original.
- O valor de uma transação deve ser maior que zero.
- O nome e a descrição não podem ser nulos, vazios ou conter apenas espaços.
- Toda transação deve possuir uma categoria compatível com seu tipo.
- Receitas aumentam o saldo da conta.
- Despesas reduzem o saldo da conta.
- O saldo da conta não pode ficar negativo. A verificação usa tolerância de meio centavo para absorver o erro de arredondamento do `double`.
- Operações inválidas devem ser recusadas sem comprometer o estado da conta.
- O tipo de uma transação não pode ser alterado em uma atualização.
- O extrato completo apresenta as transações na ordem de registro, com saldo acumulado e saldo final.

As validações de inserção e atualização seguem a ordem estabelecida pelo enunciado:

1. Nome e descrição.
2. Categoria.
3. Valor.
4. Saldo.

### Exceções

| Exceção | Situação |
| --- | --- |
| `NomeInvalidoOuNuloException` | Nome ou descrição inválidos. |
| `CategoriaNaoDefinidaException` | Categoria ausente ou incompatível com o tipo da transação. |
| `ValorInvalidoException` | Valor menor ou igual a zero. |
| `SaldoInsuficienteException` | Operação que deixaria o saldo negativo. |
| `TransacaoNaoEncontradaException` | Tentativa de realizar uma operação sobre uma transação inexistente na conta. |

As exceções são tratadas por meio de blocos `try/catch`, permitindo a apresentação de mensagens de erro e a continuidade da execução do roteiro de demonstração.

## Roteiro de demonstração

A classe `Main` executa o roteiro de demonstração estabelecido no enunciado do trabalho, utilizando a conta de Maria Souza.

### 1. Inserção de transações válidas

| ID | Operação | Valor (R$) | Saldo esperado (R$) |
| ---: | --- | ---: | ---: |
| 1 | Salário | +3.500,00 | 3.500,00 |
| 2 | Conta de luz | -180,50 | 3.319,50 |
| 3 | Supermercado | -650,00 | 2.669,50 |
| 4 | Consultoria | +800,00 | 3.469,50 |
| 5 | Internet e telefone | -119,90 | 3.349,60 |

Saldo esperado após a inserção das cinco transações: **R$ 3.349,60**.

### 2. Atualização e remoção

- Atualização da transação 3 para R$ 700,00.
- Remoção da transação 4.
- Preservação dos identificadores das transações restantes: 1, 2, 3 e 5.

| Operação | Saldo esperado (R$) |
| --- | ---: |
| Atualização da transação 3 | 3.299,60 |
| Remoção da transação 4 | 2.499,60 |

### 3. Situações de exceção

O programa demonstra as situações de exceção E1 a E7 previstas no enunciado, além do teste adicional E8.

| Teste | Situação | Exceção esperada |
| --- | --- | --- |
| E1 | Inserção de despesa superior ao saldo disponível. | `SaldoInsuficienteException` |
| E2 | Inserção de transação com valor negativo. | `ValorInvalidoException` |
| E3 | Inserção de transação com nome vazio. | `NomeInvalidoOuNuloException` |
| E4 | Inserção de transação sem categoria. | `CategoriaNaoDefinidaException` |
| E5 | Inserção de receita com categoria incompatível. | `CategoriaNaoDefinidaException` |
| E6 | Remoção de receita que deixaria o saldo negativo. | `SaldoInsuficienteException` |
| E7 | Atualização de despesa que deixaria o saldo negativo. | `SaldoInsuficienteException` |
| E8 | Remoção de uma transação inexistente. | `TransacaoNaoEncontradaException` |

O resultado esperado é que todas as operações inválidas sejam recusadas, preservando o saldo e as transações registradas na conta.

### 4. Conferência do saldo final

Ao final das situações de exceção, o programa verifica se o saldo corresponde ao valor esperado:

```text
Saldo final da conta: R$ 2.499,60
Conferência: OK (Saldo corresponde a R$ 2.499,60)
```

### 5. Funcionalidades complementares

Após a conferência do saldo, o programa demonstra:

- Extrato filtrado por categoria (`Alimentação`) e por intervalo de datas (01/10/2026 a 09/10/2026), por meio da sobrecarga do método `imprimir` de `Extrato`.
- Uso do repositório genérico `Repositorio<Despesa>`, com adição, busca por identificador e listagem de despesas. O repositório é independente da conta e não altera o saldo.
- Resumo financeiro com quantidade, total e média de receitas e despesas.

## Documentação

A documentação complementar está organizada no diretório `docs/`:

- [Diagrama de classes UML (PDF)](docs/uml/diagrama.pdf), com o [código-fonte do diagrama em Mermaid](docs/uml/diagrama.md).
- [Relatório (PDF)](docs/relatorio/relatorio.pdf).

O relatório apresenta o mapa dos conceitos de orientação a objetos, as decisões de projeto, a divisão de tarefas, o roteiro de testes com os resultados obtidos, as limitações conhecidas do sistema e a declaração do uso de ferramentas de apoio.

## Contexto acadêmico

Projeto desenvolvido como trabalho prático da disciplina de Orientação por Objetos, na Universidade de Brasília (UnB).