package controlegastos.modelo;

import java.time.LocalDate;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, double valor,
                   LocalDate data, Categoria categoria) {

        super(nome, descricao, valor, data, categoria);
    }

    // Sobrecarga de construtor: sem data, usa a data de hoje
    public Receita(String nome, String descricao, double valor,
                   Categoria categoria) {

        super(nome, descricao, valor, categoria);
    }

    // Sobrescrita: receita aumenta o saldo
    @Override
    public double getEfeito() {
        return valor;
    }

    // Sobrescrita: tipo da transação
    @Override
    public TipoTransacao getTipo() {
        return TipoTransacao.RECEITA;
    }
}