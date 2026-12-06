package controlegastos.app;

import java.time.LocalDate;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.Despesa;
import controlegastos.modelo.Receita;
import controlegastos.modelo.Titular;
import controlegastos.modelo.Transacao;
import controlegastos.servico.Conta;
import controlegastos.servico.Extrato;
import controlegastos.servico.Formatador;
import controlegastos.servico.Imprimivel;
import controlegastos.servico.RegistroTransacoes;
import controlegastos.servico.Repositorio;

public class Main {
    public static void main(String[] args) {
        Titular titular = new Titular("Maria Souza");
        Conta conta = new Conta(titular);
        RegistroTransacoes registro = conta;
        Imprimivel imprimivel = conta;

        // Seção 4.1
        System.out.println("=== Transações Válidas ===");
        try {
            registro.inserir(new Receita("Empresa Alfa Ltda.", "Salário", 3500.00,
                    LocalDate.of(2026, 10, 1), Categoria.SALARIOS));
            registro.inserir(new Despesa("Companhia de Energia", "Conta de luz", 180.50,
                    LocalDate.of(2026, 10, 5), Categoria.LUZ));
            registro.inserir(new Despesa("Supermercado Bom Preço", "Compras do mês", 650.00,
                    LocalDate.of(2026, 10, 8), Categoria.ALIMENTACAO));
            registro.inserir(new Receita("João Silva (cliente)", "Serviço de consultoria", 800.00,
                    LocalDate.of(2026, 10, 10), Categoria.HONORARIOS));
            registro.inserir(new Despesa("Operadora Conecta", "Internet e telefone", 119.90,
                    LocalDate.of(2026, 10, 12), Categoria.COMUNICACOES));
        } catch (ControleGastosException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
        imprimivel.imprimirExtrato();

        // Seção 4.2
        System.out.println("\n=== Atualização e remoção ===");
        try {
            registro.atualizar(3, new Despesa("Supermercado Bom Preço", "Compras do mês", 700.00,
                    LocalDate.of(2026, 10, 8), Categoria.ALIMENTACAO));
            System.out.println("Saldo após atualizar transação 3: R$ "
                    + Formatador.formatar(registro.getSaldo()));

            registro.remover(4);
            System.out.println("Saldo após remover transação 4: R$ "
                    + Formatador.formatar(registro.getSaldo()));
        } catch (ControleGastosException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
        imprimivel.imprimirExtrato();

        // Seção 4.3
        System.out.println("\n=== Situações de Exceção ===");

        // E1: (SaldoInsuficienteException)
        try {
            registro.inserir(new Despesa("Concessionária Veloz", "Parcela do Veículo", 5000.00,
                    LocalDate.of(2026, 10, 15), Categoria.TRANSPORTE));
        } catch (ControleGastosException e) {
            System.out.println("[E1] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // E2: (ValorInvalidoException)
        try {
            registro.inserir(new Despesa("Padaria Pão Quente", "Lanche da Tarde", -50.00,
                    LocalDate.of(2026, 10, 15), Categoria.ALIMENTACAO));
        } catch (ControleGastosException e) {
            System.out.println("[E2] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // E3: (NomeInvalidoOuNuloException)
        try {
            registro.inserir(new Despesa("", "Compra", 20.00,
                    LocalDate.of(2026, 10, 15), Categoria.ALIMENTACAO));
        } catch (ControleGastosException e) {
            System.out.println("[E3] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // E4: (CategoriaNaoDefinidaException)
        try {
            registro.inserir(new Despesa("Farmácia Vida", "Medicamentos", 40.00,
                    LocalDate.of(2026, 10, 15), null));
        } catch (ControleGastosException e) {
            System.out.println("[E4] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // E5: (CategoriaNaoDefinidaException)
        try {
            registro.inserir(new Receita("Empresa Alfa Ltda", "Reembolso", 200.00,
                    LocalDate.of(2026, 10, 15), Categoria.LUZ));
        } catch (ControleGastosException e) {
            System.out.println("[E5] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // E6: (SaldoInsuficienteException)
        try {
            registro.remover(1);
        } catch (ControleGastosException e) {
            System.out.println("[E6] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // E7: (SaldoInsuficienteException)
        try {
            registro.atualizar(2, new Despesa("Companhia de Energia", "Conta de Luz", 9000.00,
                    LocalDate.of(2026, 10, 5), Categoria.LUZ));
        } catch (ControleGastosException e) {
            System.out.println("[E7] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // E8: (TransacaoNaoEncontradaException)
        try {
            registro.remover(99);
        } catch (ControleGastosException e) {
            System.out.println("[E8] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("\n=== Conferência Do Saldo Final ===");
        double saldoFinal = registro.getSaldo();
        System.out.println("Saldo final da conta: R$ " + Formatador.formatar(saldoFinal));
        if (Math.abs(saldoFinal - 2499.60) < 0.001) {
            System.out.println("Conferência: OK (Saldo corresponde a R$ 2.499,60)");
        } else {
            System.out.println("Conferência: Divergente (esperado R$ 2.499,60)");
        }

        // Funcionalidades complementares
        System.out.println("\n=== Extratos filtrados (sobrecarga) ===");
        Extrato extrato = new Extrato(conta);
        extrato.imprimir(Categoria.ALIMENTACAO);
        extrato.imprimir(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 9));

        System.out.println("\n=== Repositório genérico (paramétrico) ===");
        Repositorio<Despesa> despesas = new Repositorio<>();
        for (Transacao t : conta.getTransacoes()) {
            if (t instanceof Despesa) {
                despesas.adicionar((Despesa) t); // coerção: cast explícito após instanceof
            }
        }
        // 40 é int e o construtor espera double: coerção implícita
        despesas.adicionar(new Despesa("Cinema Central", "Ingresso", 40, Categoria.LAZER));
        Despesa d = despesas.buscarPorId(3); // sem cast: o tipo é garantido pelo genérico
        System.out.println("Despesa 3: " + d);
        System.out.println("Despesas no repositório: " + despesas.listar().size());

        System.out.println("\n=== Resumo da Conta ===");
        conta.imprimirResumo();
    }
}
