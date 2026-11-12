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
    private final List<Transacao> transacoes = new ArrayList<>(); // POLIMORFISMO DE INCLUSÃO
    private double saldo = 0.0;

    public Conta(Titular titular) { this.titular = titular; }

    public Titular getTitular() { return titular; }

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
    public double getSaldo() { return saldo; }

    @Override
    public void imprimirExtrato() {
        new Extrato(this).imprimir();
    }

    private Transacao buscarPorId(int id) throws ControleGastosException {
        for (Transacao t : transacoes) {
            if (t.getId() == id) return t;
        }
        throw new ValorInvalidoException("Transação não encontrada: " + id);
    }

    private void verificarSaldo(double novoSaldo, double valorOperacao) throws SaldoInsuficienteException {
        if (novoSaldo < 0) {
            throw new controlegastos.excecoes.SaldoInsuficienteException(this.saldo, valorOperacao);
        }
    }

	}