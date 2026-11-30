package controlegastos.servico;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.modelo.Titular;
import controlegastos.modelo.Transacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Conta implements RegistroTransacoes, Imprimivel {
	private final Titular titular;
	// POLIMORFISMO DE INCLUSÃO: a lista é tipada com a superclasse abstrata
	// Transacao,
	// permitindo armazenar Receita e Despesa misturadas na mesma coleção e
	// tratá-las de forma uniforme
	private final List<Transacao> transacoes = new ArrayList<>();
	private double saldo = 0.0;

	public Conta(Titular titular) {
		this.titular = titular;
	}

	public Titular getTitular() {
		return titular;
	}

	public List<Transacao> getTransacoes() {
		return Collections.unmodifiableList(transacoes);
	}

    @Override
    public void inserir(Transacao t) throws ControleGastosException {
        Validador.validar(t);
        verificarSaldo(saldo + t.getEfeito(), t.getEfeito());
        transacoes.add(t);
        saldo += t.getEfeito();
    }

    @Override
    public void atualizar(int id, Transacao nova) throws ControleGastosException {
        Validador.validar(nova);
        Transacao antiga = buscarPorId(id);
        double novoSaldo = saldo - antiga.getEfeito() + nova.getEfeito();
        verificarSaldo(novoSaldo, nova.getEfeito());
        transacoes.set(transacoes.indexOf(antiga), nova);
        saldo = novoSaldo;
    }

    @Override
    public void remover(int id) throws ControleGastosException {
        Transacao t = buscarPorId(id);
        verificarSaldo(saldo - t.getEfeito(), t.getEfeito());
        transacoes.remove(t);
        saldo -= t.getEfeito();
    }

	@Override
	public double getSaldo() {
		double total = 0.0;
		// POLIMORFISMO DE INCLUSÃO: percorre a lista de Transacao chamando getEfeito()
		// sem usar if ou instanceof por tipo. Em tempo de execução, cada subclasse
		// Receita ou Despesa executa sua própria regra (+valor ou -valor)
		// permitindo incluir novos tipos de transação no futuro sem alterar este laço
		for (Transacao t : transacoes) {
			total += t.getEfeito();
		}
		return total;
	}

	@Override
	public void imprimirExtrato() {
		new Extrato(this).imprimir();
	}

	private Transacao buscarPorId(int id) throws ControleGastosException {
		for (Transacao t : transacoes) {
			if (t.getId() == id)
				return t;
		}
		throw new ValorInvalidoException("Transação não encontrada: " + id);
	}

    private void verificarSaldo(double novoSaldo, double valorOperacao) throws SaldoInsuficienteException {
        if (novoSaldo < 0) {
            throw new controlegastos.excecoes.SaldoInsuficienteException(this.saldo, valorOperacao);
        }
    }

	}
