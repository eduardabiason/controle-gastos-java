# Diagrama de classes – Controle de Gastos

```mermaid
classDiagram
direction TB

class Exception

namespace excecoes {
    class ControleGastosException {
        +ControleGastosException(mensagem: String)
    }
    class ValorInvalidoException {
        +ValorInvalidoException(mensagem: String)
    }
    class NomeInvalidoOuNuloException {
        +NomeInvalidoOuNuloException(mensagem: String)
    }
    class CategoriaNaoDefinidaException {
        +CategoriaNaoDefinidaException(mensagem: String)
    }
    class SaldoInsuficienteException {
        -serialVersionUID$ long
        +SaldoInsuficienteException(saldoAtual: double, valorTentado: double)
    }
    class TransacaoNaoEncontradaException {
        +TransacaoNaoEncontradaException(id: long)
    }
}

namespace modelo {
    class Transacao {
        <<abstract>>
        -proximoId$ long
        #id long
        #nome String
        #descricao String
        #valor double
        #data LocalDate
        #categoria Categoria
        +Transacao(nome: String, descricao: String, valor: double, data: LocalDate, categoria: Categoria)
        +Transacao(nome: String, descricao: String, valor: double, categoria: Categoria)
        #Transacao(id: long, nome: String, descricao: String, valor: double, data: LocalDate, categoria: Categoria)
        +getEfeito()* double
        +getTipo()* TipoTransacao
        +copiarComId(id: long)* Transacao
        +formatarValor(valor: double)$ String
        +toString() String
        +getId() long
        +getNome() String
        +getDescricao() String
        +getValor() double
        +getData() LocalDate
        +getCategoria() Categoria
    }
    class Receita {
        +Receita(nome: String, descricao: String, valor: double, data: LocalDate, categoria: Categoria)
        +Receita(nome: String, descricao: String, valor: double, categoria: Categoria)
        -Receita(id: long, nome: String, descricao: String, valor: double, data: LocalDate, categoria: Categoria)
        +getEfeito() double
        +getTipo() TipoTransacao
        +copiarComId(id: long) Transacao
    }
    class Despesa {
        +Despesa(nome: String, descricao: String, valor: double, data: LocalDate, categoria: Categoria)
        +Despesa(nome: String, descricao: String, valor: double, categoria: Categoria)
        -Despesa(id: long, nome: String, descricao: String, valor: double, data: LocalDate, categoria: Categoria)
        +getEfeito() double
        +getTipo() TipoTransacao
        +copiarComId(id: long) Transacao
    }
    class TipoTransacao {
        <<enumeration>>
        RECEITA
        DESPESA
    }
    class Categoria {
        <<enumeration>>
        SALARIOS
        HONORARIOS
        RENDIMENTOS
        OUTRAS_RECEITAS
        MORADIA
        LUZ
        AGUA
        COMUNICACOES
        ALIMENTACAO
        TRANSPORTE
        SAUDE
        EDUCACAO
        LAZER
        OUTRAS_DESPESAS
        -tipo TipoTransacao
        -rotulo String
        -Categoria(tipo: TipoTransacao, rotulo: String)
        +getTipo() TipoTransacao
        +toString() String
    }
    class Titular {
        -nome String
        +Titular(nome: String)
        +getNome() String
    }
}

namespace servico {
    class RegistroTransacoes {
        <<interface>>
        +inserir(t: Transacao) void
        +atualizar(id: int, nova: Transacao) void
        +remover(id: int) void
        +getSaldo() double
    }
    class Imprimivel {
        <<interface>>
        +imprimirExtrato() void
    }
    class Conta {
        -titular Titular
        -transacoes List~Transacao~
        +Conta(titular: Titular)
        +getTitular() Titular
        +getTransacoes() List~Transacao~
        +inserir(t: Transacao) void
        +atualizar(id: int, nova: Transacao) void
        +remover(id: int) void
        +getSaldo() double
        +imprimirExtrato() void
        +imprimirResumo() void
        -buscarPorId(id: int) Transacao
        -verificarSaldo(novoSaldo: double, valorOperacao: double) void
    }
    class Validador {
        -Validador()
        +validar(t: Transacao)$ void
        -validarNomeDescricao(t: Transacao)$ void
        -validarCategoria(t: Transacao)$ void
        -validarValor(t: Transacao)$ void
        ~textoVazio(s: String)$ boolean
    }
    class Extrato {
        -conta Conta
        +Extrato(conta: Conta)
        +imprimir() void
        +imprimir(categoria: Categoria) void
        +imprimir(inicio: LocalDate, fim: LocalDate) void
    }
    class Formatador {
        -Formatador()
        +formatar(valor: double)$ String
    }
    class Repositorio~T~ {
        -itens List~T~
        +adicionar(item: T) void
        +buscarPorId(id: int) T
        +remover(id: int) void
        +listar() List~T~
    }
}

namespace app {
    class Main {
        +main(args: String[])$ void
    }
}

note for Repositorio "T extends Transacao (polimorfismo paramétrico)"
note for Transacao "Atributos final: transações são imutáveis. Conta.atualizar troca o objeto mantendo o ID (copiarComId)."

%% Herança
Receita --|> Transacao
Despesa --|> Transacao
ControleGastosException --|> Exception
ValorInvalidoException --|> ControleGastosException
NomeInvalidoOuNuloException --|> ControleGastosException
CategoriaNaoDefinidaException --|> ControleGastosException
SaldoInsuficienteException --|> ControleGastosException
TransacaoNaoEncontradaException --|> ControleGastosException

%% Realização de interfaces
Conta ..|> RegistroTransacoes
Conta ..|> Imprimivel

%% Associações e composição
Conta "1" *-- "0..*" Transacao
Conta --> "1" Titular
Extrato --> "1" Conta
Transacao --> Categoria
Transacao --> TipoTransacao
Categoria --> TipoTransacao

%% Dependências (uso)
RegistroTransacoes ..> ControleGastosException
Conta ..> Validador
Conta ..> Extrato
Conta ..> Formatador
Conta ..> Receita
Conta ..> Despesa
Conta ..> SaldoInsuficienteException
Conta ..> CategoriaNaoDefinidaException
Conta ..> TransacaoNaoEncontradaException
Validador ..> Transacao
Validador ..> NomeInvalidoOuNuloException
Validador ..> CategoriaNaoDefinidaException
Validador ..> ValorInvalidoException
Extrato ..> Transacao
Extrato ..> Categoria
Extrato ..> Formatador
Repositorio ..> Transacao
Main ..> Titular
Main ..> Conta
Main ..> Receita
Main ..> Despesa
Main ..> Categoria
Main ..> Formatador
Main ..> Extrato
Main ..> Repositorio
Main ..> Transacao
Main ..> RegistroTransacoes
Main ..> Imprimivel
Main ..> ControleGastosException
```

Legenda: `-` private, `#` protected, `~` pacote, `+` public, `$` estático, `*` abstrato.