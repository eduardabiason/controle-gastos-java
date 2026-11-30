package controlegastos.servico;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.TransacaoNaoEncontradaException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.modelo.Despesa;
import controlegastos.modelo.Receita;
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
        if (antiga.getClass() != nova.getClass()) {
            throw new ValorInvalidoException("Não é possível trocar o tipo da transação " + id);
        }
        double novoSaldo = saldo - antiga.getEfeito() + nova.getEfeito();
        verificarSaldo(novoSaldo, nova.getEfeito());
        antiga.setNome(nova.getNome());
        antiga.setDescricao(nova.getDescricao());
        antiga.setValor(nova.getValor());
        antiga.setData(nova.getData());
        antiga.setCategoria(nova.getCategoria());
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

    public void imprimirResumo() {
        int qtdReceitas = 0;
        int qtdDespesas = 0;
        double totalReceitas = 0;
        double totalDespesas = 0;

        for (Transacao t : transacoes) {
            if (t instanceof Receita) {
                Receita r = (Receita) t;
                qtdReceitas++;
                totalReceitas += r.getValor();
            } else if (t instanceof Despesa) {
                Despesa d = (Despesa) t;
                qtdDespesas++;
                totalDespesas += d.getValor();
            }
        }

        double mediaReceitas = qtdReceitas > 0 ? totalReceitas / qtdReceitas : 0;
        double mediaDespesas = qtdDespesas > 0 ? totalDespesas / qtdDespesas : 0;

        System.out.println("Receitas: " + qtdReceitas + " | Total: R$ " + Formatador.formatar(totalReceitas)
                + " | Média: R$ " + Formatador.formatar(mediaReceitas));
        System.out.println("Despesas: " + qtdDespesas + " | Total: R$ " + Formatador.formatar(totalDespesas)
                + " | Média: R$ " + Formatador.formatar(mediaDespesas));
    }

    private Transacao buscarPorId(int id) throws ControleGastosException {
        for (Transacao t : transacoes) {
            if (t.getId() == id)
                return t;
        }
        throw new TransacaoNaoEncontradaException(id);
    }

    private void verificarSaldo(double novoSaldo, double valorOperacao) throws SaldoInsuficienteException {
        if (novoSaldo < 0) {
            throw new SaldoInsuficienteException(this.saldo, valorOperacao);
        }
    }
}