package controlegastos.app;

import java.time.LocalDate;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.Despesa;
import controlegastos.modelo.Receita;
import controlegastos.modelo.Titular;
import controlegastos.servico.Conta;
import controlegastos.servico.Formatador;

public class Main {
	public static void main(String[] args) {
		Titular titular = new Titular("Maria Souza");
		Conta conta = new Conta(titular);
		
		//Seção 4.1
		System.out.println("=== Transações Válidas ===");
		try {
			conta.inserir(new Receita("Empresa Alfa Ltda.", "Salário", 3500.00, LocalDate.of(2026, 10, 1),
					Categoria.SALARIOS));
			conta.inserir(new Despesa("Companhia de Energia", "Conta de luz", 180.50, LocalDate.of(2026, 10, 5),
					Categoria.LUZ));
			conta.inserir(new Despesa("Supermercado Bom Preço", "Compras do mês", 650.00, LocalDate.of(2026, 10, 8),
					Categoria.ALIMENTACAO));
			conta.inserir(new Receita("João Silva (cliente)", "Serviço de consultoria", 800.00,
					LocalDate.of(2026, 10, 10), Categoria.HONORARIOS));
			conta.inserir(new Despesa("Operadora Conecta", "Internet e telefone", 119.90, LocalDate.of(2026, 10, 12),
					Categoria.COMUNICACOES));
		} catch (ControleGastosException e) {
			System.out.println("Erro inesperado: " + e.getMessage());
		}
		conta.imprimirExtrato();

		//Seção 4.2
		System.out.println("\n=== Atualização e remoção ===");
		try {
			conta.atualizar(3, new Despesa("Supermercado Bom Preço", "Compras do mês", 700.00,
					LocalDate.of(2026, 10, 8), Categoria.ALIMENTACAO));
			System.out.println("Saldo após atualizar transação 3: R$ " + Formatador.formatar(conta.getSaldo()));

			conta.remover(4);
			System.out.println("Saldo após remover transação 4: R$ " + Formatador.formatar(conta.getSaldo()));
		} catch (ControleGastosException e) {
			System.out.println("Erro inesperado: " + e.getMessage());
		}
		conta.imprimirExtrato();

		//Seção 4.3
		System.out.println("\n=== Situações de Exceção ===");

		// E1: (SaldoInsuficienteException)
		try {
			conta.inserir(new Despesa("Concessionária Veloz", "Parcela do Veículo", 5000.00, LocalDate.of(2026, 10, 15),
					Categoria.TRANSPORTE));
		} catch (ControleGastosException e) {
			System.out.println("[E1] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}

		// E2: (ValorInvalidoException)
		try {
			conta.inserir(new Despesa("Padaria Pão Quente", "Lanche da Tarde", -50.00, LocalDate.of(2026, 10, 15),
					Categoria.ALIMENTACAO));
		} catch (ControleGastosException e) {
			System.out.println("[E2] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}
		// E3: (NomeInvalidoOuNuloException)
		try {
			conta.inserir(new Despesa("", "Compra", 20.00, LocalDate.of(2026, 10, 15), Categoria.ALIMENTACAO));
		} catch (ControleGastosException e) {
			System.out.println("[E3] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}
		// E4: (CategoriaNaoDefinidaException)
		try {
			conta.inserir(new Despesa("Farmácia Vida", "Medicamentos", 40.00, LocalDate.of(2026, 10, 15), null));
		} catch (ControleGastosException e) {
			System.out.println("[E4] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}
		// E5: (CategoriaNaoDefinidaException)
		try {
			conta.inserir(
					new Receita("Empresa Alfa Ltda", "Reembolso", 200.00, LocalDate.of(2026, 10, 15), Categoria.LUZ));
		} catch (ControleGastosException e) {
			System.out.println("[E5] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}
		// E6: (SaldoInsuficienteException)
		try {
			conta.remover(1);
		} catch (ControleGastosException e) {
			System.out.println("[E6] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}
		// E7: (SaldoInsuficienteException)
		try {
			conta.atualizar(2, new Despesa("Companhia de Energia", "Conta de Luz", 9000.00, LocalDate.of(2026, 10, 5),
					Categoria.LUZ));
		} catch (ControleGastosException e) {
			System.out.println("[E7] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}
		// E8: (TransacaoNaoEncontradaException)
		try {
    		conta.remover(99);
		} catch (ControleGastosException e) {
    		System.out.println("[E8] " + e.getClass().getSimpleName() + ": " + e.getMessage());
		}

		System.out.println("\n=== Conferência Do Saldo Final ===");
		double saldoFinal = conta.getSaldo();
		System.out.println("Saldo final da conta: R$ " + Formatador.formatar(saldoFinal));
		if (Math.abs(saldoFinal - 2499.60) < 0.001) {
			System.out.println("Conferência: OK (Saldo corresponde a R$ 2.499,60)");
		} else {
			System.out.println("Conferência: Divergente (esperado R$ 2.499,60)");
		}
	}
}
